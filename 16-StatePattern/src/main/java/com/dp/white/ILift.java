package com.dp.white;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 16:34
 * @Description: ILift
 */
public interface ILift {

    int OPENING_STATE = 1;
    int CLOSING_STATE = 2;
    int RUNNING_STATE = 3;
    int STOPPING_STATE = 4;


    void setState(Integer state);

    void open();

    void close();

    void run();

    void stop();
}
