package com.dp.white;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 16:37
 * @Description: Lift
 */
public class Lift implements ILift {

    private Integer state;

    @Override
    public void setState(Integer state) {
        this.state = state;
    }

    @Override
    public void open() {
        switch (state) {
            case OPENING_STATE:
                System.out.println("电梯已经处于开启状态，无需再次开启");
                break;
            case CLOSING_STATE:
                System.out.println("电梯开启");
                setState(OPENING_STATE);
                break;
            case RUNNING_STATE:
                System.out.println("电梯已经处于运行状态，无法开启");
                break;
            case STOPPING_STATE:
                System.out.println("电梯已经处于停止状态，电梯开启");
                setState(OPENING_STATE);
                break;
            default:
                System.out.println("错误");
        }
    }

    @Override
    public void close() {
        switch (state) {
            case OPENING_STATE:
                System.out.println("电梯关闭");
                setState(CLOSING_STATE);
                break;
            case CLOSING_STATE:
                System.out.println("电梯已经处于关闭状态，无需再次关闭");
                break;
            case RUNNING_STATE:
                System.out.println("电梯停止");
                setState(STOPPING_STATE);
                break;
            case STOPPING_STATE:
                System.out.println("电梯停止");
                setState(CLOSING_STATE);
                break;
            default:
                System.out.println("错误");
        }
    }

    @Override
    public void run() {
        switch (state) {
            case OPENING_STATE:
                System.out.println("电梯停止");
                setState(STOPPING_STATE);
                break;
            case CLOSING_STATE:
                System.out.println("电梯停止");
                break;
            case RUNNING_STATE:
                System.out.println("电梯已经处于运行状态，无需再次运行");
                break;
            case STOPPING_STATE:
                System.out.println("电梯运行");
                setState(RUNNING_STATE);
                break;
            default:
                System.out.println("错误");
        }
    }


    @Override
    public void stop() {
        switch (state) {
            case OPENING_STATE:
            case RUNNING_STATE:
                System.out.println("电梯停止");
                setState(STOPPING_STATE);
                break;
            case CLOSING_STATE:
                System.out.println("电梯停止");
                break;
            case STOPPING_STATE:
                System.out.println("电梯已经处于停止状态，无需再次停止");
                break;
            default:
                System.out.println("错误");
        }
    }
}
