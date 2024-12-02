package com.framework.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 13:27
 * @Description: PropertyValue封装Bean标签的属性
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropertyValue {

    private String name;
    private String ref;
    private String value;

}
