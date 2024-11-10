package com.dp.class_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-15 19:58
 * @Description: OfoBuilder
 */
public class OfoBuilder extends Builder {
    @Override
    public void buildFrame() {
        bike.setFrame("铝合金车架");
    }

    @Override
    public void buildSeat() {
        bike.setSeat("橡胶车座");
    }

    @Override
    public Bike createBike() {
        return bike;
    }
}
