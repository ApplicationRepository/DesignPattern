package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-23 19:50
 * @Description: AbstractBox
 */
public abstract class AbstractBox {

    public abstract String getShape();

    public void display(String color) {
        System.out.println("Shape: " + getShape() + ",Color: " + color);

    }

}
