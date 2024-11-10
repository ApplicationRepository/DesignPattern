package com.dp.demo02;

import lombok.Data;

/**
 * @Author: Admin
 * @DateTime: 2024-10-14 20:24
 * @Description: Citation
 */
@Data
public class Citation implements Cloneable {

    private String name;

    @Override
    public Citation clone() throws CloneNotSupportedException {
        return (Citation) super.clone();
    }

    public void show() {
        System.out.println(this.name + "获得奖状");
    }
}
