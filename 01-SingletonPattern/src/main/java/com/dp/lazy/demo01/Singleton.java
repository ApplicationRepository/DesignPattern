package com.dp.lazy.demo01;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 10:48
 * @Description: 懒汉式, 首次使用创建实例
 */
public class Singleton {

    private static Singleton instance;

    private Singleton() {
    }

    public static synchronized Singleton getInstance() {
        if (instance == null) {
            //如果为null,还没有创建实例
            instance = new Singleton();
        }
        return instance;
    }
}
