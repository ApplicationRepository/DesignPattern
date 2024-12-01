package com.dp;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 11:47
 * @Description: Context
 */
public class Context {

    private final Map<Variable, Integer> map = new HashMap<>();

    public void assign(Variable variable, int value) {
        map.put(variable, value);
    }

    public int getValue(Variable variable) {
        return map.get(variable);
    }
}
