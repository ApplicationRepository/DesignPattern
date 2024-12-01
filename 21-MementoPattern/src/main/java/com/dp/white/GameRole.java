package com.dp.white;

import lombok.Data;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 10:56
 * @Description: GameRole
 */
@Data
public class GameRole {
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


    public void initState() {
        this.vit = 100;
        this.atk = 100;
        this.def = 100;
    }

    public void fight() {
        this.vit = 0;
        this.atk = 0;
        this.def = 0;
    }

    public RoleStateMemento saveState() {
        return new RoleStateMemento(vit, atk, def);
    }

    public void recoverState(RoleStateMemento roleStateMemento) {
        this.vit = roleStateMemento.getVit();
        this.atk = roleStateMemento.getAtk();
        this.def = roleStateMemento.getDef();
    }

    public void display() {
        System.out.println("角色当前状态：");
        System.out.println("生命：" + vit);
        System.out.println("攻击：" + atk);
        System.out.println("防御：" + def);
    }

}
