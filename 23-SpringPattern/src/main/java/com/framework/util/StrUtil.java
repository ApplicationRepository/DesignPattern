package com.framework.util;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 14:54
 * @Description: StrUtil
 */
public class StrUtil {

    private StrUtil() {

    }

    public static String getSetterMethod(String fieldName) {
        return "set" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
    }
}
