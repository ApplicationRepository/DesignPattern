package com.dp.object_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-20 16:03
 * @Description: Computer
 */
public class Computer {

    public String readSd(SdCard sdCard) {
        if (sdCard == null) {
            throw new NullPointerException("sdCard is null");
        }
        return sdCard.readSd();
    }
}
