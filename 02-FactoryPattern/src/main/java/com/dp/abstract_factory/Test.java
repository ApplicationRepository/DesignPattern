package com.dp.abstract_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-13 10:34
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        ItalyDessertFactory italyDessertFactory = new ItalyDessertFactory();
        Coffee coffee = italyDessertFactory.createCoffee();
        Dessert dessert = italyDessertFactory.createDessert();

        System.out.println(coffee.getName());
        dessert.show();
    }
}
