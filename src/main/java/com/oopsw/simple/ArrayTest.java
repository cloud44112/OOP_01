package com.oopsw.simple;

import java.util.Arrays;

public class ArrayTest {
    public static void main(String[] args) {
        //알고리즘 테스트 - 오름차순, 내림차순
        int[] arr = {5, 3, 8, 1, 2};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        System.out.println("=========================================");
        Arrays.stream(arr).forEach(System.out::println);
        System.out.println("=========================================");
        for(int i = arr.length - 1; i >= 0; i--){
            System.out.println(arr[i]);
        }
        System.out.println("=========================================");
        Arrays.stream(arr).forEach(tmp -> System.out.println(tmp*10));
    }
}
