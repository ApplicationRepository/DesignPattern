package com.dp.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 17:01
 * @Description: Run
 */
public class Run extends LiftState {
    @Override
    public void open() {

    }

    @Override
    public void close() {

    }

    @Override
    public void run() {
        System.out.println("电梯正在运行");
    }

    @Override
    public void stop() {
        super.context.setLiftState(Context.STOP);
        super.context.getLiftState().stop();
    }
}
