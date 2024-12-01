package com.dp.black;


/**
 * @Author: Admin
 * @DateTime: 2024-12-01 11:07
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        System.out.println("------大战Boss前------");
        GameRole gameRole = new GameRole();
        gameRole.initState();
        gameRole.display();
        RoleStateCaretaker roleStateCaretaker = new RoleStateCaretaker();
        roleStateCaretaker.setMemento(gameRole.saveState());
        System.out.println("------大战Boss后------");
        gameRole.fight();
        gameRole.display();
        System.out.println("------恢复之前的状态------");
        gameRole.recoverState(roleStateCaretaker.getMemento());
        gameRole.display();
    }
}
