package com.dp.demo03;

/**
 * @Author: Admin
 * @DateTime: 2024-10-15 20:17
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        Phone phone = new Phone.Builder()
                .cpu("cpu")
                .screen("screen")
                .build();

        System.out.println(phone);

        Bike bike = Bike.builder()
                .memory("memory")
                .build();

        System.out.println(bike);
    }
}
