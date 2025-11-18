package com.korit.test.ex;

public class EX1 {
    public static void main(String[] args) {
        int kor = 75;
        int eng = 87;
        int math = 92;

        // 1. 총점 구하기
        int sum = kor + eng + math;

        // 2. 평균 구하기
        double avg = (double) sum / 3;

        // 3. 최고점 구하기
        int max = kor;
        if (eng > max) {
            max = eng;
        }
        if (math > max) {
            max = math;
        }

        System.out.println("총점: " + sum);
        System.out.println("평균: " + avg);
        System.out.println("최고점: " + max);
    }
}
