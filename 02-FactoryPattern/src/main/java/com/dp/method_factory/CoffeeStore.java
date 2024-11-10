package com.dp.method_factory;


/**
 * @Author: Admin
 * @DateTime: 2024-10-12 12:33
 * @Description: CoffeeStore
 */
public class CoffeeStore {

    private CoffeeFactory coffeeFactory;


    public void setCoffeeFactory(CoffeeFactory coffeeFactory) {
        this.coffeeFactory = coffeeFactory;
    }

    public Coffee orderCoffee() {
        Coffee coffee = coffeeFactory.createCoffee();
        coffee.addSugar();
        coffee.addMilk();
        return coffee;

    }
}
