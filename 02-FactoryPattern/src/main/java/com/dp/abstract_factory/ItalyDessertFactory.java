package com.dp.abstract_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-13 10:32
 * @Description: ItalyDessertFactory
 */
public class ItalyDessertFactory implements DessertFactory {
    @Override
    public Coffee createCoffee() {
        return new LatteCoffee();
    }

    @Override
    public Dessert createDessert() {
        return new Tiramisu();
    }
}
