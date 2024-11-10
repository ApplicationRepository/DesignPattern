package com.dp.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-10-15 19:57
 * @Description: MobileBuilder
 */
public class MobileBuilder extends Builder {

    @Override
    public void buildFrame() {
        bike.setFrame("碳纤维车架");
    }

    @Override
    public void buildSeat() {
        bike.setSeat("真皮车座");
    }

    @Override
    public Bike createBike() {
        return bike;
    }
}
