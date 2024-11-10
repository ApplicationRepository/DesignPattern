package com.dp.static_proxy;

/**
 * @Author: Admin
 * @DateTime: 2024-10-16 20:46
 * @Description: TrainStation
 */
public class TrainStation implements SellTicket {
    @Override
    public void sell() {
        System.out.println("火车站买票");
    }
}
