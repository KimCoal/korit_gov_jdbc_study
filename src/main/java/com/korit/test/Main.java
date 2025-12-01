package com.korit.test;

import com.korit.test.dao.UserDao;
import com.korit.test.entity.User;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserDao userDao = UserDao.getInstance();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("메뉴");
            System.out.println("1. 회원가입");
            System.out.println("2. user_id 단건 조회");
            System.out.println("q. 종료");

            System.out.println("메뉴를 입력해 주세요");
            System.out.print(">>> ");

            String selectMenu = scanner.nextLine();

            if ("q".equalsIgnoreCase(selectMenu)) {
                System.out.println("정상종료");
                break;
            } else if ("1".equalsIgnoreCase(selectMenu)) {
                System.out.println("회원가입");
                System.out.println("username");
                System.out.print(">>> ");
                String username = scanner.nextLine();
                System.out.println("password");
                System.out.print(">>> ");
                String password = scanner.nextLine();
                System.out.println("age");
                int age = Integer.parseInt(scanner.nextLine());

                User newUser = User.builder()
                        .username(username)
                        .password(password)
                        .age(age)
                        .build();

                // userDao에서 addUser 필요

                int a = userDao.addUser(newUser);

                if (a > 0) {
                    System.out.println("추가된 행 갯수 : " + a);
                    System.out.println("추가된 유저 : " + newUser);
                } else {
                    System.out.println("추가 실패");
                }


            } else if ("2".equalsIgnoreCase(selectMenu)) {
                System.out.println("user_id 단건조회");
                System.out.println("user_id");
                System.out.print(">>> ");
                int userId = Integer.parseInt(scanner.nextLine());

                // userDao에서 findByUserId 필요

                User foundUser = userDao.findByUserId(userId);

                if (foundUser != null) {
                    System.out.println("검색 결과 : " + foundUser);
                } else {
                    System.out.println("조회 결과가 없습니다");
                }


            } else {
                System.out.println("메뉴를 잘못 입력하셨습니다.");
            }
        }
    }
}
