package com.dp.method_factory;


/**
 * @Author: Admin
 * @DateTime: 2024-10-13 10:02
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        CoffeeStore coffeeStore = new CoffeeStore();
        coffeeStore.setCoffeeFactory(new AmericanCoffeeFactory());
        coffeeStore.orderCoffee();
    }
}
