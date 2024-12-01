package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 19:29
 * @Description: Test
 */
public class Test {
    public static void main(String[] args) {
        //创建订阅者
        SubscriptionSubject subscriptionSubject = new SubscriptionSubject();
        subscriptionSubject.attach(new WeiXinUser("张三"));
        subscriptionSubject.attach(new WeiXinUser("李四"));

        subscriptionSubject.notify("Java设计模式精讲");
    }
}
