package com.dp.object_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-20 16:07
 * @Description: SdAdapterTf
 */
public class SdAdapterTf implements SdCard {

    private TfCard tfCard;

    public SdAdapterTf(TfCard tfCard) {
        this.tfCard = tfCard;
    }

    @Override
    public String readSd() {
        System.out.println("Adapter read tf card");
        return this.tfCard.readTf();
    }

    @Override
    public void writeSd(String message) {
        System.out.println("Adapter write tf card");
        this.tfCard.writeTf(message);
    }
}
