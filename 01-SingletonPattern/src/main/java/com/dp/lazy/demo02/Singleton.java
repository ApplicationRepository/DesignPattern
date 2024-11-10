package com.dp.lazy.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 11:06
 * @Description: 懒汉式, 双重检查锁
 */
public class Singleton {

    private static volatile Singleton instance;

    private Singleton() {
    }

    public static Singleton getInstance() {
        //第一次判断
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
