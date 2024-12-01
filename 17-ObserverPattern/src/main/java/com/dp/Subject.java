package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 19:22
 * @Description: Subject
 */
public interface Subject {

    //添加订阅者
    void attach(Observer observer);

    //删除订阅者
    void detach(Observer observer);

    //通知订阅者更新信息
    void notify(String message);
}
