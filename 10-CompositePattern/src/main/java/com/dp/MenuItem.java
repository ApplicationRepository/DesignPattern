package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 21:24
 * @Description: MenuItem
 */
public class MenuItem extends MenuComponent {

    public MenuItem(String name, Integer level) {
        this.name = name;
        this.level = level;
    }

    @Override
    public void print() {
        for (int i = 0; i < this.level; i++) {
            System.out.print("——");
        }
        System.out.println(this.name);
    }
}
