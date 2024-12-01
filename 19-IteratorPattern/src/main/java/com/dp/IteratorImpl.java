package com.dp;

import java.util.List;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 20:08
 * @Description: StudentIteratorImpl
 */
public class IteratorImpl implements Iterator {

    private List<T> list;

    private Integer position = 0;

    public IteratorImpl(List<T> list) {
        this.list = list;
    }

    @Override
    public boolean hasNext() {
        return position < list.size();
    }

    @Override
    public T next() {
        T t = list.get(position);
        position++;
        return t;
    }
}
