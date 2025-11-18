package com.korit.study01;

import com.korit.study01.config.DBconfig;
import com.korit.study01.dao.UserDao;
import com.korit.study01.entity.User;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        UserDao userDao = UserDao.getInstance();

        // insert
        User user = User.builder()
                .username("coal2572")
                .password("qwer1234")
                .age(25)
                .build();

        int count = userDao.addUser(user);
        System.out.println("추가된 행 개수 : " + count);
        System.out.println("추가된 유저 정보 : " + user);

        User foundUser = userDao.findByUsername("coal");
        System.out.println("foundUser = " + foundUser);

//        List<User> userList = userDao.getUserAllList();
//        userList.forEach(System.out::println);
//
//        List<User> userList1 = userDao.findByKeywordByUserName("l1");
//        userList1.forEach(System.out::println);

    }
}