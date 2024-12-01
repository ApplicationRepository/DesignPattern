package com.dp;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 20:13
 * @Description: StudentAggregateImpl
 */
public class AggregateImpl implements Aggregate {

    private List<T> tList = new ArrayList<>();

    @Override
    public void addStudent(T t) {
        tList.add(t);
    }

    @Override
    public void removeStudent(T t) {
        tList.remove(t);
    }

    @Override
    public Iterator getStudentIterator() {
        return new IteratorImpl(tList);
    }
}
