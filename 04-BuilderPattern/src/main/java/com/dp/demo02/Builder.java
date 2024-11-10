package com.dp.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-10-15 19:54
 * @Description: Builder
 */
public abstract class Builder {

    protected Bike bike = new Bike();

    public abstract void buildFrame();

    public abstract void buildSeat();

    public abstract Bike createBike();

    public Bike construct() {
        this.buildFrame();
        this.buildSeat();
        return this.createBike();
    }

}
