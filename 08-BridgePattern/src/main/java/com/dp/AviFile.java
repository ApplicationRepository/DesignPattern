package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 19:58
 * @Description: AviFile
 */
public class AviFile implements VideoFile {

    @Override
    public void decode(String fileName) {
        System.out.println("AVI file decode " + fileName);
    }
}
