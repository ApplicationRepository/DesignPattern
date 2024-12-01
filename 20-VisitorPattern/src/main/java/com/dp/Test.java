package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 10:42
 * @Description: Test
 */
public class Test {
    public static void main(String[] args) {
        Home home = new Home();
        home.addAnimal(new Dog());
        home.addAnimal(new Cat());
        home.action(new Owner());

    }
}
