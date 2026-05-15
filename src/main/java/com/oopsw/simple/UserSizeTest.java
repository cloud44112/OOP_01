package com.oopsw.simple;

import lombok.AllArgsConstructor;
import lombok.ToString;

//사이즈는 S, M, L, XL - 이름은 정해졌지만 실제 구현, 표준이 없다.
enum Size{
    S, M, L, XL
}
//고객 정보는 이름, 사이즈가 있다.--> 실제사이즈

@AllArgsConstructor
@ToString
class UserData{
    private String name;
    private Size size;
    private float sizeCm;
}

public class UserSizeTest {
    public static void main(String[] args) {
        System.out.println(new UserData("홍길동", Size.M, 100.0f));
    }
}
