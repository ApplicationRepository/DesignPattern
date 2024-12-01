package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 19:45
 * @Description: People
 */
public abstract class Person {

    protected String name;
    protected Mediator mediator;

    public Person(String name, Mediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }
}
