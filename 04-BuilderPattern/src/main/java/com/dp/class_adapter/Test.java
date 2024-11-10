package com.dp.class_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-15 20:02
 * @Description: Test
 */
public class Test {
    public static void main(String[] args) {
        Director director = new Director(new MobileBuilder());
        Bike bike = director.construct();
        System.out.println(bike);
    }
}
