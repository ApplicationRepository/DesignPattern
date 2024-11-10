package com.dp.cglib_proxy;

/**
 * @Author: Admin
 * @DateTime: 2024-10-17 19:51
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        ProxyFactory proxyFactory = new ProxyFactory();
        TrainStation trainStation = proxyFactory.getProxyObject();
        trainStation.sell();
    }
}
