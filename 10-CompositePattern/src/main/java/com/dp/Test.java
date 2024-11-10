package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 21:26
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {

        MenuComponent menu1 = new Menu("菜单管理", 2);
        menu1.add(new MenuItem("页面访问", 3));
        menu1.add(new MenuItem("展开菜单", 3));
        menu1.add(new MenuItem("编辑菜单", 3));
        menu1.add(new MenuItem("新增菜单", 3));


        MenuComponent menu2 = new Menu("权限管理", 2);
        menu2.add(new MenuItem("页面访问", 3));
        menu2.add(new MenuItem("提交保存", 3));


        MenuComponent menu3 = new Menu("角色管理", 2);
        menu3.add(new MenuItem("页面访问", 3));
        menu3.add(new MenuItem("新增角色", 3));
        menu3.add(new MenuItem("修改角色", 3));

        MenuComponent menuComponent = new Menu("系统管理", 1);
        menuComponent.add(menu1);
        menuComponent.add(menu2);
        menuComponent.add(menu3);

        menuComponent.print();
    }
}
