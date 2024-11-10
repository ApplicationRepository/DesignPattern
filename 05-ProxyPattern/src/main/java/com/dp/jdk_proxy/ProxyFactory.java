package com.dp.jdk_proxy;


import java.lang.reflect.Proxy;

/**
 * @Author: Admin
 * @DateTime: 2024-10-16 20:55
 * @Description: ProxyFactory
 */
public class ProxyFactory {

    private TrainStation trainStation = new TrainStation();

    public SellTicket getProxyObject() {
        return (SellTicket) Proxy.newProxyInstance(
                trainStation.getClass().getClassLoader(),
                trainStation.getClass().getInterfaces(),
                (proxy, method, args) -> {
                    System.out.println("代收点收取服务费用-(jdk动态代理)");
                    return method.invoke(trainStation, args);
                }
        );
    }
}
