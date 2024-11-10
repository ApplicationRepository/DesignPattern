package com.dp.lazy.demo03;

import java.io.Serializable;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 11:14
 * @Description: 懒汉式, 静态内部类
 */
public class Singleton implements Serializable {

    private static Boolean isFirstCreateInstance = Boolean.FALSE;

    //避免反射破坏单例
    private Singleton() {
        synchronized (Singleton.class) {
            if (isFirstCreateInstance) {
                throw new RuntimeException("不能创建多个对象");
            }
            isFirstCreateInstance = true;
        }
    }

    public static Singleton getInstance() {
        return SingletonHolder.INSTANCE;
    }

    //避免反序列化破坏单例,反序列化自动调用该方法
    public Object readResolve() {
        return SingletonHolder.INSTANCE;
    }

    private static class SingletonHolder {
        private static final Singleton INSTANCE = new Singleton();
    }
}
