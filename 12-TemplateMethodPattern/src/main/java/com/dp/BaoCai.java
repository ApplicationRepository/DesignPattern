package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-28 20:29
 * @Description: BaoCai
 */
public class BaoCai extends Cook {

    @Override
    public void pourVegetable() {
        System.out.println("倒入包菜");
    }

    @Override
    public void pourSauce() {
        System.out.println("导入辣椒");
    }
}
