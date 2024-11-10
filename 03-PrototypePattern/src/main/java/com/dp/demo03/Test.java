package com.dp.demo03;


/**
 * @Author: Admin
 * @DateTime: 2024-10-14 20:35
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) throws CloneNotSupportedException {

        Student student = new Student("张三");

        Citation citation = new Citation(student);

        Citation cloneCitation = citation.clone();
        cloneCitation.getStudent().setName("李四");

        citation.show();
        cloneCitation.show();


    }
}
