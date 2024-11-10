package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-21 19:58
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {

        FastFood fastFood = new FriedRice();
        System.out.println(fastFood);

        Egg egg = new Egg(fastFood);
        System.out.println(egg);

    }
}
