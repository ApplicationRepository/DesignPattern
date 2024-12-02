package com.framework.bean.factory.support;

import com.framework.bean.BeanDefinition;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 13:56
 * @Description: BeanDefinitionRegistry
 */
public interface BeanDefinitionRegistry {

    void registerBeanDefinition(String beanName, BeanDefinition beanDefinition);

    void removeBeanDefinition(String beanName);

    BeanDefinition getBeanDefinition(String beanName);

    boolean containsBeanDefinition(String beanName);

    int getBeanDefinitionCount();

    String[] getBeanDefinitionNameArray();


}
