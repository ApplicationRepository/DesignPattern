package com.dp.object_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-20 15:55
 * @Description: TfCard
 */
public interface TfCard {

    //从TF卡读取数据
    String readTf();

    //写入数据到Tf
    void writeTf(String message);
}
