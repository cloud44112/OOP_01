package com.oopsw.simple;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

//사용자 - 이름, 포인트
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserObject {
    private String name;
    private int point;
    public String toString() {
        return "이름 : " + name + ", 포인트 : " + point;

    }

    public static void main(String[] args) {
        UserObject userObject = new UserObject();
//        userObject.setName("name");
//        userObject.setPoint(100);

        System.out.println(userObject.getName());
        System.out.println(userObject.getPoint());

        UserObject userObject2 = new UserObject("이순신", 200);

        System.out.println(userObject2.getName());
        System.out.println(userObject2.getPoint());
        System.out.println(userObject2);
    }

}
