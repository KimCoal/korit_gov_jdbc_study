package com.korit.study03;

import com.korit.study03.dto.BoardReqDto;
import com.korit.study03.service.BoardService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BoardService boardService = BoardService.getInstance();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("==================");
            System.out.println("[ Board ]");
            System.out.println("1. 게시물 추가");
            System.out.println("2. id 단건조회");
            System.out.println("3. username 전체조회");
            System.out.println("4. 키워드 검색 조회");
            System.out.println("q. 종료");
            System.out.println("==================");
            System.out.print("메뉴를 입력해 주세요 : ");
            String selectMenu = scanner.nextLine();

            if ("q".equalsIgnoreCase(selectMenu)) {
                System.out.println("정상적으로 종료되었습니다.");
                break;
            } else if ("1".equals(selectMenu)) {
                // 게시물 추가 addBoard
                // 제목은 중복확인하기
                BoardReqDto boardReqDto = new BoardReqDto();
                while (true) {
                    System.out.println("[ board title ]");
                    System.out.print(">>> ");
                    String inputTitle = scanner.nextLine().trim();
                    if (inputTitle.isBlank()) {
                        System.out.println("빈칸을 입력할 수 없습니다.");
                        continue;
                    }

                    if (boardService.isDuplicatedBoardTitle(inputTitle)) {
                        System.out.println("중복된 제목입니다.");
                        continue;
                    }
                    boardReqDto.setBoardTitle(inputTitle);
                    break;

                }

                while (true) {
                    System.out.println("[ board content ]");
                    System.out.print(">>> ");
                    String inputContent = scanner.nextLine();
                    if (inputContent.isBlank()) {
                        System.out.println("빈칸을 입력할 수 없습니다.");
                        continue;
                    }
                    boardReqDto.setContent(inputContent);
                    break;
                }

                while (true) {
                    System.out.println("[ board username ]");
                    System.out.print(">>> ");
                    String inputUsername = scanner.nextLine();
                    if (inputUsername.isBlank()) {
                        System.out.println("빈칸을 입력할 수 없습니다.");
                        continue;
                    }
                    boardReqDto.setUsername(inputUsername);
                    break;
                }
                // addBoard 필요
                if (boardService.addBoard(boardReqDto)==0) {
                    System.out.println("board 등록에 실패했습니다.");
                } else {
                    System.out.println("board 등록에 성공했습니다.");
                }

            } else if ("2".equals(selectMenu)) {
                // id 단건조회
                while (true) {
                    int inputId;
                    while (true) {
                        System.out.println("[ board id ]");
                        System.out.print(">>> ");
                        String input = scanner.nextLine();

                        try {
                            inputId = Integer.parseInt(input);
                            break;

                        } catch (NumberFormatException e) {
                            System.out.println("숫자만 입력할 수 있습니다.");
                        }
                    }
                    // findByBoardId 필요
                    if (boardService.findByBoardId(inputId).isEmpty()) {
                        System.out.println("게시물 정보를 찾을 수 없습니다.");
                    } else {
                        System.out.println(boardService.findByBoardId(inputId));
                        break;
                    }

                }
            } else if ("3".equals(selectMenu)) {
                // username 전체조회
                while (true) {
                    System.out.println("[ username ]");
                    System.out.print(">>> ");
                    String inputUsername = scanner.nextLine();
                    if (inputUsername.isBlank()) {
                        System.out.println("빈칸을 입력할 수 없습니다.");
                        continue;
                    }
                    // findByUsername 필요
                    if (boardService.findByUsername(inputUsername) == null) {
                        System.out.println("게시물 정보를 찾을 수 없습니다.");
                    } else {
                        boardService.findByUsername(inputUsername).forEach(System.out::println);
                        break;
                    }
                }
            } else if ("4".equals(selectMenu)) {
                // 키워드 검색 조회
                while (true) {
                    System.out.println("[ title OR content ]");
                    System.out.print(">>> ");
                    String inputTitleOrContent = scanner.nextLine();
                    if (inputTitleOrContent.isBlank()) {
                        System.out.println("빈칸을 입력할 수 없습니다.");
                        continue;
                    }
                    // findByTitleOrContent 필요
                    if (boardService.findByTitleORContent(inputTitleOrContent) == null) {
                        System.out.println("게시물 정보를 찾을 수 없습니다.");
                    } else {
                        boardService.findByTitleORContent(inputTitleOrContent).forEach(System.out::println);
                        break;
                    }
                }
            } else {
                System.out.println("메뉴를 다시 입력해주세요.");
            }
        }
    }
}
