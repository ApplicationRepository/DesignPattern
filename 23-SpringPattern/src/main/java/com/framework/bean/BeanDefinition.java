package com.framework.bean;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 13:46
 * @Description: BeanDefinition
 */
public class BeanDefinition {

    private String id;
    private String className;
    private MutablePropertyValue mutablePropertyValues;


    public BeanDefinition() {
        this.mutablePropertyValues = new MutablePropertyValue();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public MutablePropertyValue getMutablePropertyValues() {
        return mutablePropertyValues;
    }

    public void setMutablePropertyValues(MutablePropertyValue mutablePropertyValues) {
        this.mutablePropertyValues = mutablePropertyValues;
    }
}
