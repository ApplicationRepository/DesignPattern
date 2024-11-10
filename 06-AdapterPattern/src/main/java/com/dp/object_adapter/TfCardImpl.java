package com.dp.object_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-20 15:57
 * @Description: TfCardImpl
 */
public class TfCardImpl implements TfCard {


    @Override
    public String readTf() {
        return "TF Card read msg:Hello World,TF Card";
    }

    @Override
    public void writeTf(String message) {
        System.out.println("TF Card write msg:" + message);
    }
}
