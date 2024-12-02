package com.framework.bean.factory;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 14:25
 * @Description: BeanFactory
 */
public interface BeanFactory {

    Object getBean(String beanName) throws Exception;

    <T> T getBean(String beanName, Class<? extends T> clazz) throws Exception;
}
