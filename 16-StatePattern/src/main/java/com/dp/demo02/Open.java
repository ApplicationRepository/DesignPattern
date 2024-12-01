package com.dp.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 17:00
 * @Description: Open
 */
public class Open extends LiftState {

    @Override
    public void open() {
        System.out.println("电梯开启");
    }

    @Override
    public void close() {
        super.context.setLiftState(Context.CLOSE);
        super.context.close();
    }

    @Override
    public void run() {

    }

    @Override
    public void stop() {

    }
}
