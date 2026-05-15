package com.oopsw.simple;
//데이터 명확 VO, TO, 멤버 데이터, 생성자, ....

record ObjectVO(String name, int size){
    public ObjectVO{
        if(name ==null || name.length() < 2)
            throw new RuntimeException("이름은 2글자 이상 부터");
    }
}

public class DataClassTest {
    public static void main(String[] args) {

        System.out.println(new ObjectVO("홍", 100).name());
    }
}
