package com.framework.context.support;

import com.framework.bean.BeanDefinition;
import com.framework.bean.MutablePropertyValue;
import com.framework.bean.PropertyValue;
import com.framework.bean.factory.xml.XmlBeanDefinitionReader;
import com.framework.util.StrUtil;

import java.lang.reflect.Method;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 14:39
 * @Description: ClassPathXmlApplicationContext
 */
public class ClassPathXmlApplicationContext extends AbstractApplicationContext {


    public ClassPathXmlApplicationContext(String configLocation) {
        this.configLocation = configLocation;
        this.beanDefinitionReader = new XmlBeanDefinitionReader();
        try {
            this.refresh();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Object getBean(String beanName) throws Exception {
        if (singletonObjectMap.containsKey(beanName)) {
            return singletonObjectMap.get(beanName);
        }
        BeanDefinition beanDefinition = this.beanDefinitionReader.getRegistry().getBeanDefinition(beanName);
        String className = beanDefinition.getClassName();
        Class<?> clazz = Class.forName(className);
        Object beanObj = clazz.newInstance();

        MutablePropertyValue mutablePropertyValues = beanDefinition.getMutablePropertyValues();
        for (PropertyValue propertyValue : mutablePropertyValues) {
            String name = propertyValue.getName();
            String ref = propertyValue.getRef();
            String value = propertyValue.getValue();
            if (ref != null && !ref.isEmpty()) {
                Object refBean = this.getBean(ref);
                String setterMethod = StrUtil.getSetterMethod(name);
                Method[] clazzMethod = clazz.getMethods();
                for (Method method : clazzMethod) {
                    if (method.getName().equalsIgnoreCase(setterMethod)) {
                        method.invoke(beanObj, refBean);
                    }
                }
            }
            if (value != null && !value.isEmpty()) {
                String setterMethod = StrUtil.getSetterMethod(name);
                Method method = clazz.getMethod(setterMethod, String.class);
                method.invoke(beanObj, value);
            }
        }
        this.singletonObjectMap.put(beanName, beanObj);
        return beanObj;
    }

    @Override
    public <T> T getBean(String beanName, Class<? extends T> clazz) throws Exception {
        Object bean = getBean(beanName);
        if (bean == null) {
            return null;
        }
        return clazz.cast(bean);
    }
}
