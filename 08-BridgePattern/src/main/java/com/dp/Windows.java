package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 20:03
 * @Description: Windows
 */
public class Windows extends OperatingSystem {

    public Windows(VideoFile videoFile) {
        super(videoFile);
    }

    @Override
    public void play(String fileName) {
        super.videoFile.decode(fileName);
    }
}
