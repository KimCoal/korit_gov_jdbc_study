package com.korit.study02.service;

import com.korit.study02.dao.UserDao;
import com.korit.study02.dto.GetUserRespDto;
import com.korit.study02.dto.SignInReqDto;
import com.korit.study02.dto.SignUpReqDto;
import com.korit.study02.entity.User;
import com.korit.study02.util.PasswordEncoder;

import java.util.List;
import java.util.Optional;

public class UserService {

    private static UserService instance;
    private UserDao userDao;

    private UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public static UserService getInstance() {
        if (instance == null) {
            instance = new UserService(UserDao.getInstance());
        }
        return instance;
    }

    // 중복확인 (username, email)
    public boolean isDuplicatedUsername(String username) {
        Optional<User> foundUser = userDao.findByUsername(username);
        return foundUser.isEmpty();
    }

    public boolean isDuplicatedEmail(String email) {
        Optional<User> foundUser = userDao.findByEmail(email);
        return foundUser.isEmpty();
    }

    // 비밀번호 유효성
    public boolean isValidPassword(String password) {
        return password != null && !password.isBlank();
    }
    // 회원가입
    public void signUp (SignUpReqDto signUpReqDto) {
        userDao.addUser(signUpReqDto.toEntity());
    }
    // 로그인
    public User signIn (SignInReqDto signInReqDto) {
        Optional<User> foundUser = userDao.findByUsername(signInReqDto.getUsername());
        if (foundUser.isEmpty()) {
            System.out.println("사용자 정보를 다시 확인하세요.");
            return null;
        }
        User user = foundUser.get();

        if (!PasswordEncoder.match(signInReqDto.getPassword(), user.getPassword())) {
            System.out.println("사용자 정보를 다시 확인하세요.");
            return null;
        }
        System.out.println("로그인 성공");
        return user;
    }
    // 회원 전체 조회
    public List<GetUserRespDto> getAllUserList() {
        return userDao.getUserAllList();
    }
    // 회원 검색
    public List<GetUserRespDto> searchByUsername (String username) {
        return userDao.searchByUsername(username);
    }

    // 회원 키워드 검색
    public List<GetUserRespDto> searchByKeywordByUsername (String str) {
        return userDao.searchByKeywordUsername(str);
    }
}
