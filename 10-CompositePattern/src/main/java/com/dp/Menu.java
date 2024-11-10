package com.dp;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 21:18
 * @Description: Menu
 */
public class Menu extends MenuComponent {

    private List<MenuComponent> menuComponentList;

    public Menu(String name, Integer level) {
        this.name = name;
        this.level = level;
        this.menuComponentList = new ArrayList<>();
    }

    @Override
    public void add(MenuComponent menuComponent) {
        this.menuComponentList.add(menuComponent);
    }

    @Override
    public void remove(MenuComponent menuComponent) {
        this.menuComponentList.remove(menuComponent);
    }

    @Override
    public MenuComponent getChild(int index) {
        return this.menuComponentList.get(index);
    }

    @Override
    public void print() {
        for (int i = 0; i < this.level; i++) {
            System.out.print("——");
        }
        System.out.println(this.name);
        menuComponentList.forEach(MenuComponent::print);
    }
}
