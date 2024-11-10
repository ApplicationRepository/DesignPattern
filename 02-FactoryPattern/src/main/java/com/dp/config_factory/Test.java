package com.dp.config_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-13 11:04
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        Coffee coffee = CoffeeFactory.createCoffee("american");
        System.out.println(coffee);
    }
}
