package com.dp;

import lombok.Data;

import java.util.HashMap;

/**
 * @Author: Admin
 * @DateTime: 2024-10-23 19:56
 * @Description: BoxFactory
 */
@Data
public class BoxFactory {

    private static final BoxFactory BOX_FACTORY = new BoxFactory();
    private HashMap<String, AbstractBox> map;

    private BoxFactory() {
        map = new HashMap<>(16);
        map.put("I", new Ibox());
        map.put("L", new Lbox());
        map.put("O", new Obox());
    }

    public static BoxFactory getInstance() {
        return BOX_FACTORY;
    }

    public AbstractBox getShape(String name) {
        return map.get(name);
    }
}
