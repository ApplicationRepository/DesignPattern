package com.framework.bean.factory.xml;

import com.framework.bean.BeanDefinition;
import com.framework.bean.MutablePropertyValue;
import com.framework.bean.PropertyValue;
import com.framework.bean.factory.support.BeanDefinitionReader;
import com.framework.bean.factory.support.BeanDefinitionRegistry;
import com.framework.bean.factory.support.SimpleBeanDefinitionRegistry;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.io.InputStream;
import java.util.List;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 14:07
 * @Description: XmlBeanDefinitionReader
 */
public class XmlBeanDefinitionReader implements BeanDefinitionReader {

    private BeanDefinitionRegistry registry;

    public XmlBeanDefinitionReader() {
        this.registry = new SimpleBeanDefinitionRegistry();
    }

    @Override
    public BeanDefinitionRegistry getRegistry() {
        return this.registry;
    }

    @Override
    public void loadBeanDefinitions(String configLocation) throws Exception {
        SAXReader saxReader = new SAXReader();
        InputStream inputStream = XmlBeanDefinitionReader.class.getClassLoader().getResourceAsStream(configLocation);
        Document document = saxReader.read(inputStream);
        Element rootElement = document.getRootElement();
        List<Element> beanElementList = rootElement.elements("bean");
        for (Element beanElement : beanElementList) {
            String id = beanElement.attributeValue("id");
            String className = beanElement.attributeValue("class");
            BeanDefinition beanDefinition = new BeanDefinition();
            beanDefinition.setId(id);
            beanDefinition.setClassName(className);

            List<Element> propertyElementList = beanElement.elements("property");

            MutablePropertyValue mutablePropertyValues = new MutablePropertyValue();

            propertyElementList.forEach(propertyElement -> {
                String name = propertyElement.attributeValue("name");
                String value = propertyElement.attributeValue("value");
                String ref = propertyElement.attributeValue("ref");
                PropertyValue propertyValue = new PropertyValue(name, ref, value);
                mutablePropertyValues.addPropertyValue(propertyValue);
            });
            beanDefinition.setMutablePropertyValues(mutablePropertyValues);
            registry.registerBeanDefinition(id, beanDefinition);
        }
    }
}
