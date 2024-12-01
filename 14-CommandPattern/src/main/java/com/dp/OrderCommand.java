package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 15:27
 * @Description: OrderCommand
 */
public class OrderCommand implements Command {

    private SeniorChef seniorChef;
    private Order order;

    public OrderCommand(SeniorChef seniorChef, Order order) {
        this.seniorChef = seniorChef;
        this.order = order;
    }

    @Override
    public void execute() {
        System.out.println(this.order.getDiningTable() + "号桌订单:");
        this.order.getFoodDir().forEach((name, num) -> this.seniorChef.makeFood(name, num));
        System.out.println(this.order.getDiningTable() + "号桌准备完毕");
    }
}
