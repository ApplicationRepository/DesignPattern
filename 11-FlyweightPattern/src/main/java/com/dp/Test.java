package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-23 20:02
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        BoxFactory boxFactory = BoxFactory.getInstance();
        AbstractBox iBox1 = boxFactory.getShape("I");
        iBox1.display("Black");

        AbstractBox iBox2 = boxFactory.getShape("I");
        iBox2.display("White");

    }
}
