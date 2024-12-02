package com.framework.bean;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 13:29
 * @Description: MutablePropertyValue 管理多个PropertyValue
 */
public class MutablePropertyValue implements Iterable<PropertyValue> {

    private final List<PropertyValue> propertyValueList;

    public MutablePropertyValue() {
        this.propertyValueList = new ArrayList<>();
    }

    public MutablePropertyValue(List<PropertyValue> propertyValueList) {
        if (propertyValueList == null) {
            this.propertyValueList = new ArrayList<>();
        } else {
            this.propertyValueList = propertyValueList;
        }
    }

    public PropertyValue[] getPropertyValueArray() {
        return this.propertyValueList.toArray(new PropertyValue[0]);
    }

    public PropertyValue getPropertyValue(String propertyName) {
        for (PropertyValue propertyValue : this.propertyValueList) {
            if (propertyValue.getName().equalsIgnoreCase(propertyName)) {
                return propertyValue;
            }
        }
        return null;
    }

    public boolean isEmpty() {
        return this.propertyValueList.isEmpty();
    }

    public MutablePropertyValue addPropertyValue(PropertyValue propertyValue) {
        for (int i = 0; i < this.propertyValueList.size(); i++) {
            PropertyValue pv = this.propertyValueList.get(i);
            if (pv.getName().equalsIgnoreCase(propertyValue.getName())) {
                this.propertyValueList.set(i, pv);
                return this;
            }
        }
        this.propertyValueList.add(propertyValue);
        return this;
    }

    public boolean contains(String propertyName) {
        return getPropertyValue(propertyName) != null;
    }

    @Override
    public Iterator<PropertyValue> iterator() {
        return this.propertyValueList.iterator();
    }

}
