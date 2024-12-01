package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 19:47
 * @Description: Tenant
 */
public class Tenant extends Person {

    public Tenant(String name, Mediator mediator) {
        super(name, mediator);
    }

    public void communicate(String message) {
        mediator.communicate(message, this);
    }

    public void getMessage(String message) {
        System.out.println("Tenant " + name + " get message: " + message);
    }
}
