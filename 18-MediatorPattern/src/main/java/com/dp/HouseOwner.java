package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 19:51
 * @Description: HouseOwner
 */
public class HouseOwner extends Person {
    public HouseOwner(String name, Mediator mediator) {
        super(name, mediator);
    }

    public void communicate(String message) {
        mediator.communicate(message, this);
    }

    public void getMessage(String message) {
        System.out.println("HouseOwner " + name + " get message: " + message);
    }
}
