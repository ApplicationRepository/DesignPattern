package com.dp.simple_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 12:33
 * @Description: 简单咖啡工厂
 */
public class SimpleCoffeeFactory {

    public static Coffee createCoffee(String coffeeType) {
        Coffee coffee;
        switch (coffeeType) {
            case "american":
                coffee = new AmericanCoffee();
                break;
            case "latte":
                coffee = new LatteCoffee();
                break;
            default:
                throw new RuntimeException("Unknown coffee type: " + coffeeType);
        }
        return coffee;
    }
}
