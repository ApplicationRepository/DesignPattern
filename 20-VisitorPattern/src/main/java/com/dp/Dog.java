package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 10:36
 * @Description: Dog
 */
public class Dog implements Animal {
    @Override
    public void accept(Person person) {
        person.feed(this);
        System.out.println("Feed Dog");
    }
}
