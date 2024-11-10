package com.dp.method_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-13 09:56
 * @Description: AmericanCoffeeFactory
 */
public class AmericanCoffeeFactory implements CoffeeFactory {

    @Override
    public Coffee createCoffee() {
        return new AmericanCoffee();
    }
}
