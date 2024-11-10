package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-28 20:20
 * @Description: AbstractClass
 */
public abstract class Cook {

    public final void cookProcess() {
        //倒油
        this.pourOil();
        //热油
        this.heatOil();
        //倒蔬菜
        this.pourVegetable();
        //倒调味料
        this.pourSauce();
        //翻炒
        this.fry();
    }

    public void pourOil() {
        System.out.println("倒油");
    }

    public void heatOil() {
        System.out.println("热油");
    }

    public abstract void pourVegetable();


    public abstract void pourSauce();

    public void fry() {
        System.out.println("炒啊炒,炒到油热");
    }
}
