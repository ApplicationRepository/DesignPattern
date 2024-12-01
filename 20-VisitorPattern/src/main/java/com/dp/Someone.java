package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 10:37
 * @Description: Owner
 */
public class Someone implements Person {

    @Override
    public void feed(Cat cat) {
        System.out.println("Someone feed cat");
    }

    @Override
    public void feed(Dog dog) {
        System.out.println("Someone feed dog");
    }
}
