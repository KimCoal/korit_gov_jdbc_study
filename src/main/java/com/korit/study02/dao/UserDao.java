package com.korit.study02.dao;

import com.korit.study02.dto.GetUserRespDto;
import com.korit.study02.entity.User;
import com.korit.study02.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDao {
    private static UserDao instance;

    private UserDao() {}

    public static UserDao getInstance() {
        if (instance == null) {
            instance = new UserDao();
        }
        return instance;
    }

    // username 조회
    public Optional<User> findByUsername (String username) {
        String sql = "SELECT * FROM user2_tb WHERE user_name = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(toUser(rs));
                } else {
                    return Optional.empty();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }


    }
    // email 조회
    public Optional<User> findByEmail (String email) {
        String sql = "SELECT * FROM user2_tb WHERE email = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(toUser(rs));
                } else {
                    return Optional.empty();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    // user추가
    public int addUser(User user) {
        String sql = "insert into user2_tb(user_id, user_name, password, email, create_dt) values (0, ?, ?, ?, now())";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());

            int updateInt = ps.executeUpdate(); // 쿼리 실행 : 변경된 행의 갯수를 반환

            return updateInt;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }

    }
    // user전체 조회
    public List<GetUserRespDto> getUserAllList() {
        String sql = "SELECT user_id, user_name, email, create_dt FROM user2_tb";
        List<GetUserRespDto> userList = new ArrayList<>();
        try(Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                userList.add(toUserExceptPass(rs));
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userList;

    }
    // user username으로 조회
    public List<GetUserRespDto> searchByUsername (String username) {
        String sql = "SELECT * FROM user2_tb WHERE user_name = ?";
        List<GetUserRespDto> userList = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    userList.add(toUserExceptPass(rs));
                }
                return userList;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // 키워드 조회
    public List<GetUserRespDto> searchByKeywordUsername (String str) {
        String sql = "SELECT user_id,user_name,email,create_dt FROM user2_tb WHERE user_name LIKE ?";
        List<GetUserRespDto> keywordUserList = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1,"%" + str + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    keywordUserList.add(toUserExceptPass(rs));
                }
                return keywordUserList;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }


    private User toUser(ResultSet rs) throws SQLException {
        return User.builder()
                .userId(rs.getInt("user_id"))
                .username(rs.getString("user_name"))
                .password(rs.getString("password"))
                .email(rs.getString("email"))
                .createDt(rs.getTimestamp("create_dt").toLocalDateTime())
                .build();
    }

    private GetUserRespDto toUserExceptPass(ResultSet rs) throws  SQLException {
        return GetUserRespDto.builder()
                .userId(rs.getInt("user_id"))
                .username(rs.getString("user_name"))
                .email(rs.getString("email"))
                .createDt(rs.getTimestamp("create_dt").toLocalDateTime())
                .build();
    }
}
