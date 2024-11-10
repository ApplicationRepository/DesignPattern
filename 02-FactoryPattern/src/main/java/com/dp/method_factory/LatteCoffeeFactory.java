package com.dp.method_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-13 09:58
 * @Description: LatteCoffeeFactory
 */
public class LatteCoffeeFactory implements CoffeeFactory {
    @Override
    public Coffee createCoffee() {
        return new LatteCoffee();
    }
}
