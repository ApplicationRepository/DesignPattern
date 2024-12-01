package com.dp.white;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 16:51
 * @Description: Test
 */
public class Test {
    public static void main(String[] args) {
        Lift lift = new Lift();
        lift.setState(ILift.OPENING_STATE);
        lift.open();
    }
}
