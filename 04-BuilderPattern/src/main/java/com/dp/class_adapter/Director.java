package com.dp.class_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-15 20:00
 * @Description: Director
 */
public class Director {

    private final Builder builder;

    public Director(Builder builder) {
        this.builder = builder;
    }

    public Bike construct() {
        builder.buildFrame();
        builder.buildSeat();
        return builder.createBike();
    }
}
