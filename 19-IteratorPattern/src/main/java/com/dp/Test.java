package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 20:15
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        AggregateImpl aggregateImpl = new AggregateImpl();
        aggregateImpl.addStudent(new T("张三", "001"));
        aggregateImpl.addStudent(new T("李四", "002"));
        aggregateImpl.addStudent(new T("王五", "003"));
        aggregateImpl.addStudent(new T("赵六", "004"));

        Iterator iterator = aggregateImpl.getStudentIterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
