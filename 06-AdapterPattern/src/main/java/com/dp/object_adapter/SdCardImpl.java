package com.dp.object_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-20 16:00
 * @Description: SdCardImpl
 */
public class SdCardImpl implements SdCard {

    @Override
    public String readSd() {
        return "SD Card read msg:Hello World,SD Card";
    }

    @Override
    public void writeSd(String message) {
        System.out.println("SD Card write msg:" + message);
    }
}
