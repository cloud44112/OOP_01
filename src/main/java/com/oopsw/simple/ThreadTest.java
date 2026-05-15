package com.oopsw.simple;
class UserThread implements Runnable{ //extends Thread
    //사용자 구현 - n개 thread 동시에 구동 - 서버, 프레임워크 솔루션
    int count = 0;
    public void run(){
        while(true){
            if(count >= 50)
                break;
            System.out.println(++count + toString());

        }
    }

}
public class ThreadTest {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().toString());
        UserThread data = new UserThread();
        Thread u1 = new Thread(data);
        Thread u2 = new Thread(data);
        u1.start();
        u2.start();
    }
}
