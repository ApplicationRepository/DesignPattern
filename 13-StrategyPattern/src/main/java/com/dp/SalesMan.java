package com.dp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: Admin
 * @DateTime: 2024-10-28 20:57
 * @Description: SalesMan
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalesMan {

    private Strategy strategy;


    public void salesManShow() {
        this.strategy.show();
    }

}
