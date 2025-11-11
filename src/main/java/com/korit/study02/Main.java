package com.korit.study02;

import com.korit.study02.dto.SignInReqDto;
import com.korit.study02.dto.SignUpReqDto;
import com.korit.study02.service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = UserService.getInstance();

        while (true) {
            System.out.println("================");
            System.out.println("[ 회원가입 ]");
            System.out.println("1. 회원가입");
            System.out.println("2. 로그인");
            System.out.println("3. 전체회원 조회");
            System.out.println("4. 회원 검색");
            System.out.println("5. 키워드 회원 검색");
            System.out.println("q. 종료");
            System.out.println("================");
            System.out.print("메뉴를 입력해주세요 : ");
            String selectMenu = scanner.nextLine();

            if ("q".equalsIgnoreCase(selectMenu)) {
                break;
            } else if ("1".equals(selectMenu)) {
                System.out.println("[ 회원가입 ]");
                SignUpReqDto signUpReqDto = new SignUpReqDto();
                while (true) {
                    System.out.println("[ username ]");
                    System.out.print(">>> ");
                    signUpReqDto.setUsername(scanner.nextLine());
                    if (!userService.isDuplicatedUsername(signUpReqDto.getUsername())) {
                        break;
                    }
                    System.out.println("이미 사용중인 username입니다.");
                }
                while (true) {
                    System.out.println("[ password ]");
                    System.out.print(">>> ");
                    signUpReqDto.setPassword(scanner.nextLine());
                    if (userService.isValidPassword(signUpReqDto.getPassword())) {
                        break;
                    }
                    System.out.println("비밀번호는 공백일수 없습니다.");
                }
                while (true) {
                    System.out.println("[ email ]");
                    System.out.print(">>> ");
                    signUpReqDto.setEmail(scanner.nextLine());
                    if (!userService.isDuplicatedEmail(signUpReqDto.getEmail())) {
                        break;
                    }
                    System.out.println("이미 사용중인 email입니다.");
                }
                userService.signUp(signUpReqDto);
                System.out.println("회원가입 완료");

            } else if ("2".equals(selectMenu)) {
                System.out.println("[ 로그인 ]");
                SignInReqDto signInReqDto = new SignInReqDto();
                while (true) {
                    System.out.println("username");
                    System.out.print(">>> ");
                    signInReqDto.setUsername(scanner.nextLine());
                    if (signInReqDto.getUsername().isBlank()) {
                        System.out.println("빈칸을 입력할 수 없습니다.");
                    } else {
                        break;
                    }
                }
                while (true) {
                    System.out.println("password");
                    System.out.print(">>> ");
                    signInReqDto.setPassword(scanner.nextLine());
                    if (signInReqDto.getPassword().isBlank()) {
                        System.out.println("빈칸을 입력할 수 없습니다.");
                    } else {
                        break;
                    }
                }
                userService.signIn(signInReqDto);
            } else if ("3".equals(selectMenu)) {
                System.out.println("[ 전체회원 조회 ]");
                System.out.println("전체 회원");
                userService.getAllUserList().forEach(System.out::println);
            } else if ("4".equals(selectMenu)) {
                System.out.println("[ 회원 검색 ]");
                System.out.println("username");
                System.out.print(">>> ");
                String searchUsername = scanner.nextLine();
                if (userService.searchByUsername(searchUsername).isEmpty()) {
                    System.out.println("회원정보를 찾을 수 없습니다.");
                } else {
                    System.out.println(userService.searchByUsername(searchUsername));
                }
            } else if ("5".equals(selectMenu)) {
                System.out.println("[ 키워드 회원 검색 ]");
                System.out.println("keyword");
                System.out.print(">>> ");
                String searchKeyword = scanner.nextLine();
                if (userService.searchByKeywordByUsername(searchKeyword).isEmpty()) {
                    System.out.println("키워드가 포함된 username을 찾을 수 없습니다.");
                } else {
                    userService.searchByKeywordByUsername(searchKeyword).forEach(System.out::println);
                }

            }
        }
    }
}
