package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 20:00
 * @Description: OperatingSystem
 */
public abstract class OperatingSystem {

    protected VideoFile videoFile;

    public OperatingSystem(VideoFile videoFile) {
        this.videoFile = videoFile;
    }

    public abstract void play(String fileName);
}
