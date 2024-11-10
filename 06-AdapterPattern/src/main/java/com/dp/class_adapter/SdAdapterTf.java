package com.dp.class_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-20 16:07
 * @Description: SdAdapterTf
 */
public class SdAdapterTf extends TfCardImpl implements SdCard {

    @Override
    public String readSd() {
        System.out.println("Adapter read tf card");
        return readTf();
    }

    @Override
    public void writeSd(String message) {
        System.out.println("Adapter write tf card");
        writeTf(message);
    }
}
