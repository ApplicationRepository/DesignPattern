package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-21 19:47
 * @Description: FriedNoodles
 */
public class FriedNoodles extends FastFood {

    public FriedNoodles() {
        super("FriedNoodles", 12D);
    }

    @Override
    public Double cost() {
        return super.getPrice();
    }
}
