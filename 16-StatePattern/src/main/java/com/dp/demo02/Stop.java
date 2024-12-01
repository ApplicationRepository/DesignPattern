package com.dp.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 17:01
 * @Description: Stop
 */
public class Stop extends LiftState {

    @Override
    public void open() {

    }

    @Override
    public void close() {
        super.context.setLiftState(Context.CLOSE);
        super.context.getLiftState().close();
    }

    @Override
    public void run() {

    }

    @Override
    public void stop() {
        System.out.println("电梯停止");
    }
}
