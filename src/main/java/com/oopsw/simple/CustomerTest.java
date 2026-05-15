package com.oopsw.simple;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

//고객은 자신의 정보를 이름 또는 나이 또는 전화번호 중 N개를 등록, 순서 중요하지 않음.
//분석 설계 ==> 해석, 경우의 수 찾아서, 나와 우리 팀원 함리적(팀 주관적으로) 선택
class Customer{
    private String name;
    private int age;
    private String phone;
    private Customer() {}//생성자가 해결 할 수 없다.
    public static Customer builder(){
        return new Customer();
    }
    public Customer name(String name){
        this.name = name;
        return this;
    }
    public Customer age(int age){
        this.age = age;
        return this;
    }
    public Customer phone(String phone){
        this.phone = phone;
        return this;
    }
    public Customer build(){
        return this;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", phone='" + phone + '\'' +
                '}';
    }
}
@Builder
@ToString
@Getter
class CustomerB{
    private String name;
    private int age;
    private String phone;
}

public class CustomerTest {
    public static void main(String[] args) {

        System.out.println(Customer.builder().phone("010-1234-5678").build());
        System.out.println(CustomerB.builder().phone("010-7134-1234").build().getPhone());
    }
}
