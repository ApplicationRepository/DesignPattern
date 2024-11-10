package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 20:05
 * @Description: Test
 */
public class Test {
    public static void main(String[] args) {
        OperatingSystem operatingSystem = new Mac(new AviFile());
        operatingSystem.play("avi.avi");
    }
}
