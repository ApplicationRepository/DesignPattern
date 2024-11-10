package com.dp.abstract_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 12:30
 * @Description: TODO
 */
public abstract class Coffee {

    public abstract String getName();

    public void addSugar() {
        System.out.println("Adding sugar");
    }

    public void addMilk() {
        System.out.println("Adding milk");
    }
}
