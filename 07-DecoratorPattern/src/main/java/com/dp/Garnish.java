package com.dp;

import lombok.Data;

/**
 * @Author: Admin
 * @DateTime: 2024-10-21 19:51
 * @Description: Garnish
 */
@Data
public abstract class Garnish extends FastFood {

    private FastFood fastFood;

    public Garnish(FastFood fastFood, String desc, Double price) {
        super(desc, price);
        this.fastFood = fastFood;
    }

}
