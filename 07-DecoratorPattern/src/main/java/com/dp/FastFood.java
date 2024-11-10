package com.dp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: Admin
 * @DateTime: 2024-10-21 19:43
 * @Description: FastFood
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class FastFood {

    private String desc;

    private Double price;

    public abstract Double cost();
}
