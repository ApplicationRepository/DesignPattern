package com.dp.black;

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

    public Memento saveState() {
        return new RoleStateMemento(vit, atk, def);
    }

    public void recoverState(Memento memento) {
        RoleStateMemento roleStateMemento = (RoleStateMemento) memento;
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

    private class RoleStateMemento implements Memento {
        private Integer vit;
        private Integer atk;
        private Integer def;

        public RoleStateMemento() {
        }

        public RoleStateMemento(Integer vit, Integer atk, Integer def) {
            this.vit = vit;
            this.atk = atk;
            this.def = def;
        }


        public Integer getVit() {
            return vit;
        }

        public void setVit(Integer vit) {
            this.vit = vit;
        }

        public Integer getAtk() {
            return atk;
        }

        public void setAtk(Integer atk) {
            this.atk = atk;
        }

        public Integer getDef() {
            return def;
        }

        public void setDef(Integer def) {
            this.def = def;
        }
    }

}
