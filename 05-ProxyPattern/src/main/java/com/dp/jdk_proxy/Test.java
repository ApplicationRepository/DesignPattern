package com.dp.jdk_proxy;

/**
 * @Author: Admin
 * @DateTime: 2024-10-16 20:49
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        ProxyFactory proxyFactory = new ProxyFactory();
        SellTicket sellTicket = proxyFactory.getProxyObject();
        sellTicket.sell();
    }
}
