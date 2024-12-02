package com.framework.context.support;

import com.framework.bean.factory.support.BeanDefinitionReader;
import com.framework.bean.factory.support.BeanDefinitionRegistry;
import com.framework.context.ApplicationContext;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 14:31
 * @Description: AbstractApplicationContext
 */
public abstract class AbstractApplicationContext implements ApplicationContext {

    protected BeanDefinitionReader beanDefinitionReader;

    protected Map<String, Object> singletonObjectMap = new HashMap<>(16);

    protected String configLocation;

    @Override
    public void refresh() throws Exception {
        beanDefinitionReader.loadBeanDefinitions(configLocation);
        finishBeanInitialization();
    }

    private void finishBeanInitialization() throws Exception {
        BeanDefinitionRegistry registry = beanDefinitionReader.getRegistry();
        String[] beanDefinitionNameArray = registry.getBeanDefinitionNameArray();
        for (String beanName : beanDefinitionNameArray) {
            getBean(beanName);
        }
    }
}
