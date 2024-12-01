package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 20:11
 * @Description: StudentAggregate
 */
public interface Aggregate {

    void addStudent(T t);

    void removeStudent(T t);

    Iterator getStudentIterator();
}
