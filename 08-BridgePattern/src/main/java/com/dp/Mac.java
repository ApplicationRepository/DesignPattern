package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 20:04
 * @Description: Mac
 */
public class Mac extends OperatingSystem {

    public Mac(VideoFile videoFile) {
        super(videoFile);
    }

    @Override
    public void play(String fileName) {
        super.videoFile.decode(fileName);
    }
}
