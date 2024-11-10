package com.dp.object_adapter;

/**
 * @Author: Admin
 * @DateTime: 2024-10-20 16:04
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        Computer computer = new Computer();
        String message = computer.readSd(new SdCardImpl());
        System.out.println(message);

        System.out.println("===========================");
        TfCardImpl tfCardImpl = new TfCardImpl();
        SdAdapterTf sdAdapterTf = new SdAdapterTf(tfCardImpl);
        String msg = computer.readSd(sdAdapterTf);
        System.out.println(msg);
    }
}
