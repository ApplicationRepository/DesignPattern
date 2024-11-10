package com.dp.simple_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 12:39
 * @Description: TODO
 */
public class Test {

    public static void main(String[] args) {
        CoffeeStore coffeeStore = new CoffeeStore();
        Coffee coffee = coffeeStore.orderCoffee("american");
        System.out.println(coffee);
    }
}
