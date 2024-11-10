package com.dp.object_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-20 15:59
 * @Description: SdCard
 */
public interface SdCard {

    //从SD卡读取数据
    String readSd();

    void writeSd(String message);
}
