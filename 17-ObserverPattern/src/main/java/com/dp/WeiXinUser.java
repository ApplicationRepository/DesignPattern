package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 19:28
 * @Description: WeiXinUser
 */
public class WeiXinUser implements Observer {

    private String name;

    public WeiXinUser(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + "收到微信消息：" + message);
    }
}
