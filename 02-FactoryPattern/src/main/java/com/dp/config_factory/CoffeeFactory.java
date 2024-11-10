package com.dp.config_factory;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.stream.Collectors;

/**
 * @Author: Admin
 * @DateTime: 2024-10-13 10:49
 * @Description: CoffeeFactory
 */
public class CoffeeFactory {

    //加载配置文件,获取配置文件的全类名,并创建对象进行存储
    private static final Map<String, Coffee> MAP = new HashMap<>(16);

    static {
        Properties properties = new Properties();
        InputStream inputStream = CoffeeFactory.class.getClassLoader().getResourceAsStream("bean.properties");
        try {
            properties.load(inputStream);
            List<String> keyList = properties.keySet().stream().map(Object::toString).collect(Collectors.toList());
            for (String key : keyList) {
                String className = properties.getProperty(key);
                //通过反射创建对象
                Class<?> clazz = Class.forName(className);
                Coffee coffee = (Coffee) clazz.newInstance();
                MAP.put(key, coffee);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static Coffee createCoffee(String coffeeName) {
        return MAP.get(coffeeName);
    }
}
