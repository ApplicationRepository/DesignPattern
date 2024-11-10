package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-21 19:54
 * @Description: Egg
 */
public class Egg extends Garnish {

    public Egg(FastFood fastFood) {
        super(fastFood, "Egg", 1D);
    }

    @Override
    public Double cost() {
        return super.getPrice() + super.getFastFood().cost();
    }

    @Override
    public String toString() {
        return super.getDesc() + " + " + super.getFastFood().getDesc() + " cost " + this.cost() + "$";
    }


}
