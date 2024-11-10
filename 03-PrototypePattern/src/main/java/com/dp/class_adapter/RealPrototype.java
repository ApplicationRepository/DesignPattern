package com.dp.class_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-14 20:14
 * @Description: RealPrototype
 */
public class RealPrototype implements Cloneable {

    public RealPrototype() {
        System.out.println("具体的原型对象被创建了");
    }

    @Override
    public RealPrototype clone() throws CloneNotSupportedException {
        System.out.println("具体原型对象复制成功");
        return (RealPrototype) super.clone();
    }
}
