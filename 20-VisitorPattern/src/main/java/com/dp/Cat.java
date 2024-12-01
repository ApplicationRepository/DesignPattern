package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 10:34
 * @Description: Cat
 */
public class Cat implements Animal {

    @Override
    public void accept(Person person) {
        person.feed(this);
        System.out.println("Feed cat");
    }
}
