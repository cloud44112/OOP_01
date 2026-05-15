package com.oopsw.simple;

public class UITest {
    public static void main(String[] args) {
        Runnable data = new Runnable() {
            public void run() {

                System.out.println("main inner thread : " );
            }
        };
        Thread thread = new Thread(data);
        thread.start();

        new Thread(() -> System.out.println("-> 내부에서 외부동작 호출")).start();
    }
}
