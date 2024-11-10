package com.dp.hungry.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 10:43
 * @Description: TODO
 */
public class Test {
    public static void main(String[] args) {
        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();
        System.out.println(singleton1 == singleton2);
    }
}
