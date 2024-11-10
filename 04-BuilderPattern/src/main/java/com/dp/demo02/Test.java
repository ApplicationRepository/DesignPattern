package com.dp.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-10-15 20:02
 * @Description: Test
 */
public class Test {
    public static void main(String[] args) {
        MobileBuilder mobileBuilder = new MobileBuilder();
        Bike bike = mobileBuilder.construct();
        System.out.println(bike);
    }
}
