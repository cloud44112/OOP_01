package com.oopsw.simple;
//입력값이 1, 2, 3, ........모름
public class OverloadingArgumentsTest {
    public static void methodA(int ... a1){
        System.out.println(a1.length);
    }

    public static void main(String[] args) {
        methodA(1,2,3,4,5);
        methodA(1,2,3);
        int[] a = {1,2,3};
        methodA(a);
    }
}
