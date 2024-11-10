package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 19:59
 * @Description: RmvbFile
 */
public class RmvbFile implements VideoFile {
    @Override
    public void decode(String fileName) {
        System.out.println("Rmvb file decode " + fileName);
    }
}
