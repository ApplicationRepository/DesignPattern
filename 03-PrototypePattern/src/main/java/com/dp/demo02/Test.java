package com.dp.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-10-14 20:28
 * @Description: Test
 */
public class Test {
    public static void main(String[] args) throws CloneNotSupportedException {
        Citation citation = new Citation();
        Citation cloneCitation = citation.clone();

        citation.setName("张三");

        cloneCitation.setName("李四");

        citation.show();
        cloneCitation.show();
    }
}
