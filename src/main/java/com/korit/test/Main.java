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
            System.out.println("2. username조회");
            System.out.println("q. 나가기");

            System.out.println("메뉴 입력");
            System.out.print(">>> ");

            String inputMenu = scanner.nextLine();

            if ("q".equalsIgnoreCase(inputMenu)) {
                break;
            } else if ("1".equalsIgnoreCase(inputMenu)) {
                // 회원가입
                System.out.println("회원가입");
                System.out.println("username");
                String username = scanner.nextLine();
                System.out.println("password");
                String password = scanner.nextLine();
                System.out.println("age");
                Integer age = Integer.parseInt(scanner.nextLine());

                User user = User.builder()
                        .username(username)
                        .password(password)
                        .age(age)
                        .build();

                int add = userDao.addUser(user);

                if (add > 0) {
                    System.out.println("추가된 행 갯수 : " + add);
                    System.out.println("추가된 user : " + user);
                } else {
                    System.out.println("추가 실패");
                }

            } else if ("2".equalsIgnoreCase(inputMenu)) {
                // username 조회
                System.out.println("username 조회");
                System.out.println("username");
                System.out.print(">>> ");

                String username = scanner.nextLine();

                User foundUser = userDao.findByUsername(username);

                if (foundUser != null) {
                    System.out.println("조회 결과 : " + foundUser);
                } else {
                    System.out.println("해당 유저가 없습니다");
                }

            } else {
                System.out.println("메뉴를 다시 입력해 주세요");
            }
        }
    }
}
