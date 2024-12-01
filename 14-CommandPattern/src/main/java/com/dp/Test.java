package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 15:36
 * @Description: Test
 */
public class Test {
    public static void main(String[] args) {
        Order order1 = new Order();
        order1.setDiningTable(1);
        order1.setFood("番茄鸡蛋面", 1);
        order1.setFood("可口可乐", 2);

        Order order2 = new Order();
        order2.setDiningTable(2);
        order2.setFood("烩面", 1);
        order2.setFood("雪碧", 2);


        SeniorChef seniorChef = new SeniorChef();
        OrderCommand command1 = new OrderCommand(seniorChef, order1);
        OrderCommand command2 = new OrderCommand(seniorChef, order2);

        Waiter waiter = new Waiter();
        waiter.setCommand(command1);
        waiter.setCommand(command2);

        waiter.orderUp();
    }
}
