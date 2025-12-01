package com.korit.test.dao;

import com.korit.test.entity.User;
import com.korit.test.util.ConnectionFactory;

import java.sql.*;

public class UserDao {
    private static UserDao instance;

    private UserDao() {}

    public static UserDao getInstance() {
        if(instance == null) {
            instance = new UserDao();
        }
        return instance;
    }

    public int addUser(User user) {
        String sql = "INSERT INTO user_tb VALUES (0,?,?,?,now())";

        try (Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setInt(3, user.getAge());

            int addLine = ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    user.setUserId(id);
                }
            }
            return addLine;

        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }

    }

    public User findByUserId(Integer userId) {
        String sql = "SELECT * FROM user_tb WHERE user_id = ?";

        try (Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? toUser(rs) : null;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

    }

    public User toUser(ResultSet rs) throws SQLException {
        return User.builder()
                .userId(rs.getInt("user_id"))
                .username(rs.getString("username"))
                .password(rs.getString("password"))
                .age(rs.getInt("age"))
                .createDt(rs.getTimestamp("create_dt").toLocalDateTime())
                .build();
    }

}
