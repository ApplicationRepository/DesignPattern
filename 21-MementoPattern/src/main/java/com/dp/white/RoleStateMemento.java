package com.dp.white;

import lombok.Data;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 11:00
 * @Description: RoleStateMemento
 */
@Data
public class RoleStateMemento {

    /**
     * 生命
     */
    private Integer vit;
    /**
     * 攻击
     */
    private Integer atk;
    /**
     * 防御
     */
    private Integer def;

    public RoleStateMemento() {
    }

    public RoleStateMemento(Integer vit, Integer atk, Integer def) {
        this.vit = vit;
        this.atk = atk;
        this.def = def;
    }
}
