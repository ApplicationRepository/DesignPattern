package com.dp.class_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-14 20:17
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) throws CloneNotSupportedException {
        RealPrototype realPrototype1 = new RealPrototype();
        RealPrototype realPrototype2 = realPrototype1.clone();
        System.out.println(realPrototype1);
        System.out.println(realPrototype2);
        System.out.println(realPrototype1 == realPrototype2);
    }
}
