package com.korit.test.ex;

public class EX5 {
    public static void main(String[] args) {
        int[] nums = {30, 10, 50, 7, 20};

        int min = nums[0];
        int minIndex = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
                minIndex = i;
            }
        }
        System.out.println("최소값 : " + min);
        System.out.println("인덱스 : " + minIndex);

    }
}
