package com.dp.static_proxy;

/**
 * @Author: Admin
 * @DateTime: 2024-10-16 20:47
 * @Description: ProxyPoint
 */
public class ProxyPoint implements SellTicket {

    private TrainStation trainStation = new TrainStation();


    @Override
    public void sell() {
        System.out.println("代理点收取一些服务费用");
        trainStation.sell();
    }

}
