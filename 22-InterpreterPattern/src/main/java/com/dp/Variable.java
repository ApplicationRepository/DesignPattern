package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 11:47
 * @Description: Variable
 */
public class Variable extends AbstractExpression {

    private String name;

    public Variable(String name) {
        this.name = name;
    }

    @Override
    public int interpret(Context context) {
        return context.getValue(this);
    }

    @Override
    public String toString() {
        return this.name;
    }
}
