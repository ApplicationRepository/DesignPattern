package com.dp.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 17:01
 * @Description: Close
 */
public class Close extends LiftState {
    @Override
    public void open() {
        super.context.setLiftState(Context.OPEN);
        super.context.open();
    }

    @Override
    public void close() {
        System.out.println("电梯关闭");
    }

    @Override
    public void run() {
        super.context.setLiftState(Context.RUN);
        super.context.run();
    }

    @Override
    public void stop() {
        super.context.setLiftState(Context.STOP);
        super.context.getLiftState().stop();
    }
}
