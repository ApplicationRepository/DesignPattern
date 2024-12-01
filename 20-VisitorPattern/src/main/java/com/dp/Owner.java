package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 10:37
 * @Description: Owner
 */
public class Owner implements Person {

    @Override
    public void feed(Cat cat) {
        System.out.println("Owner feed cat");
    }

    @Override
    public void feed(Dog dog) {
        System.out.println("Owner feed dog");
    }
}
