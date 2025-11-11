package com.korit.study03.service;

import com.korit.study03.dao.BoardDao;
import com.korit.study03.dto.BoardReqDto;
import com.korit.study03.dto.BoardRespDto;
import com.korit.study03.entity.BoradEntity;

import java.util.List;
import java.util.Optional;

public class BoardService {
    private static BoardService instance;
    private BoardDao boardDao;

    private BoardService(BoardDao boardDao) {this.boardDao = boardDao;}

    public static BoardService getInstance() {
        if (instance == null) {
            instance = new BoardService(BoardDao.getInstance());
        }
        return instance;
    }
    // 중복확인
    public boolean isDuplicatedBoardTitle(String boardTitle) {
        // findByBoardTitle 필요
        Optional<BoradEntity> foundBoard = boardDao.findByBoardTitle(boardTitle);
        return foundBoard.isPresent();
    }
    // 추가
    public int addBoard(BoardReqDto boardReqDto) {
        // addBord 필요
        return boardDao.addBoard(boardReqDto.toEntity());
    }
    // ID검색
    public Optional<BoardRespDto> findByBoardId(Integer boardId) {
        return boardDao.findByBoardId(boardId);
    }
    // USERNAME검색
    public List<BoardRespDto> findByUsername (String username) {
        // findByUsername 필요
        return boardDao.findByUsername(username);
    }
    // BOARD TITLE OR BOARD CONTENT검색
    public List<BoardRespDto> findByTitleORContent (String titleOrContent) {
        // findByTitleOrContent 필요
        return boardDao.findByTitleOrContent(titleOrContent);
    }
}
