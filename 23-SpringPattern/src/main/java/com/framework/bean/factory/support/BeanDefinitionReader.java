package com.framework.bean.factory.support;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 14:05
 * @Description: BeanDefinitionReader
 */
public interface BeanDefinitionReader {

    BeanDefinitionRegistry getRegistry();

    void loadBeanDefinitions(String configLocation) throws Exception;

}
