package com.dp.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 17:14
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        Context context = new Context();
        context.setLiftState(new Open());
        context.open();
        context.close();
        context.run();

    }
}
