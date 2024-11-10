package com.dp.hungry.demo01;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 10:22
 * @Description: 单例模式饿汉式, 静态变量,类加载创建对象实例
 */
public class Singleton {

    private static final Singleton instance = new Singleton();

    //私有构造方法
    private Singleton() {
    }

    public static Singleton getInstance() {
        return instance;
    }
}
