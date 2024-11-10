package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-21 19:54
 * @Description: Egg
 */
public class Bacon extends Garnish {


    public Bacon(FastFood fastFood) {
        super(fastFood, "Bacon", 2D);
    }

    @Override
    public Double cost() {
        return super.getPrice() + super.getFastFood().cost();
    }

    @Override
    public String getDesc() {
        return super.getDesc() + super.getFastFood().getDesc();
    }
}
