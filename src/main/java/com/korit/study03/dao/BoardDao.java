package com.korit.study03.dao;

import com.korit.study03.dto.BoardReqDto;
import com.korit.study03.dto.BoardRespDto;
import com.korit.study03.entity.BoradEntity;
import com.korit.study03.util.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BoardDao {
    private static BoardDao instance;

    private BoardDao() {}

    public static BoardDao getInstance() {
        if (instance == null) {
            instance = new BoardDao();
        }
        return instance;
    }
    // title로 찾기
    public Optional<BoradEntity> findByBoardTitle(String boardTitle) {
        String sql = "SELECT * FROM board_tb WHERE board_title = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, boardTitle);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(toBoard(rs));
                } else {
                    return Optional.empty();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return  Optional.empty();
        }

    }
    // board추가하기
    public int addBoard (BoradEntity boardEntity) {
        String sql = "INSERT INTO board_tb(board_id, board_title, content, username, create_dt) values (0,?,?,?,now())";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
            ) {

            ps.setString(1, boardEntity.getBoardTitle());
            ps.setString(2, boardEntity.getContent());
            ps.setString(3, boardEntity.getUsername());

            int updateInt = ps.executeUpdate();
            return updateInt;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    // findByBoardId
    public Optional<BoardRespDto> findByBoardId(Integer boardId) {
        String sql = "SELECT * FROM board_tb WHERE board_id = ?";
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, boardId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(toBoardExceptID(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public List<BoardRespDto> findByUsername (String username) {
        String sql = "SELECT * FROM board_tb WHERE username = ?";
        List<BoardRespDto> findByUsernameList = new ArrayList<>();
        try (Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    findByUsernameList.add(toBoardExceptID(rs));
                }
                return findByUsernameList;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<BoardRespDto> findByTitleOrContent(String titleOrContent) {
        String sql = "SELECT * FROM board_tb WHERE board_title LIKE ? OR content LIKE ? ORDER BY create_dt DESC";
        List<BoardRespDto> findByTitleOrContentList = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, "%" + titleOrContent + "%");
            ps.setString(2, "%" + titleOrContent + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    findByTitleOrContentList.add(toBoardExceptID(rs));
                }
                return findByTitleOrContentList;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }

    }

    private BoradEntity toBoard(ResultSet rs) throws SQLException {
        return BoradEntity.builder()
                .boardId(rs.getInt("board_id"))
                .boardTitle(rs.getString("board_title"))
                .content(rs.getString("content"))
                .username(rs.getString("username"))
                .createDt((rs.getTimestamp("create_dt").toLocalDateTime()))
                .build();
    }

    private BoardRespDto toBoardExceptID(ResultSet rs) throws SQLException {
        return BoardRespDto.builder()
                .boardTitle(rs.getString("board_title"))
                .content(rs.getString("content"))
                .username(rs.getString("username"))
                .createDt((rs.getTimestamp("create_dt").toLocalDateTime()))
                .build();
    }

}
