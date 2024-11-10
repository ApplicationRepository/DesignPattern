package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-28 20:59
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        SalesMan salesman = new SalesMan(new StrategyA());
        salesman.salesManShow();
    }
}
