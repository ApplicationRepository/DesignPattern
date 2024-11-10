package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-21 19:45
 * @Description: FiredRice
 */
public class FriedRice extends FastFood {

    public FriedRice() {
        super("FriedRice", 10D);
    }

    @Override
    public Double cost() {
        return super.getPrice();
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
