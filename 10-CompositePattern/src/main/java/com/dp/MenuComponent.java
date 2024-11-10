package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 21:09
 * @Description: MenuComponent
 */
public abstract class MenuComponent {

    protected String name;
    protected Integer level;

    public void add(MenuComponent menuComponent) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void remove(MenuComponent menuComponent) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public MenuComponent getChild(int index) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getName() {
        return this.name;
    }

    public abstract void print();
}
