package com.dp.hungry.demo01;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 10:29
 * @Description: 测试类
 */
public class Test {

    public static void main(String[] args) {
        Singleton singleton1 = Singleton.getInstance();
        System.out.println(singleton1);

        Singleton singleton2 = Singleton.getInstance();
        System.out.println(singleton2);

        System.out.println(singleton1 == singleton2);
    }
}
