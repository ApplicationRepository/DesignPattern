package com.dp.abstract_factory;

/**
 * @Author: Admin
 * @DateTime: 2024-10-13 10:29
 * @Description: DessertFactory
 */
public interface DessertFactory {

    //生成咖啡
    Coffee createCoffee();

    Dessert createDessert();
}
