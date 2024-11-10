package com.dp.simple_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 12:33
 * @Description: TODO
 */
public class CoffeeStore {

    public Coffee orderCoffee(String coffeeType) {
        Coffee coffee = SimpleCoffeeFactory.createCoffee(coffeeType);
        coffee.addSugar();
        coffee.addMilk();
        return coffee;
    }
}
