package com.dp.hungry.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-10-12 10:40
 * @Description: 单例模式恶汉式, 静态代码块 类加载创建对象实例
 */
public class Singleton {

    //声明Singleton类型变量
    private static final Singleton instance;

    //静态代码块进行赋值
    static {
        instance = new Singleton();
    }

    private Singleton() {
    }

    public static Singleton getInstance() {
        return instance;
    }
}
