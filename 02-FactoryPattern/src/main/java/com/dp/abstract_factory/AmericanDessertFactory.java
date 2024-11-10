package com.dp.abstract_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-13 10:30
 * @Description: AmericanDessertFactory
 */
public class AmericanDessertFactory implements DessertFactory {
    @Override
    public Coffee createCoffee() {
        return new AmericanCoffee();
    }

    @Override
    public Dessert createDessert() {
        return new MatchaMousse();
    }
}
