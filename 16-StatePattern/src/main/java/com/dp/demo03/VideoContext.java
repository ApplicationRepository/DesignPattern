package com.dp.demo03;

/**
 * 使用享元模式 , 共享同一个对象
 * <p>
 * 上下文也有 play , pause , speed , stop 等状态
 * 执行这些方法时 , 调用状态的相应方法
 */
public class VideoContext {

    public final static PlayState PLAY_STATE = new PlayState();
    public final static PauseState PAUSE_STATE = new PauseState();
    public final static SpeedState SPEED_STATE = new SpeedState();
    public final static StopState STOP_STATE = new StopState();
    /**
     * 当前的状态
     */
    private VideoState videoState;

    public VideoState getVideoState() {
        return videoState;
    }

    /**
     * 将传入的 VideoState , 赋值给当前的 VideoState videoState 成员
     * 除此之外 , 还要设置 VideoState 的上下文 , 即该类本身
     * 将当前的环境 VideoContext , 通知到各个状态实现类
     *
     * @param videoState
     */
    public void setVideoState(VideoState videoState) {
        this.videoState = videoState;
        this.videoState.setVideoContext(this);
    }

    public void play() {
        this.videoState.play();
    }

    public void pause() {
        this.videoState.pause();
    }

    public void speed() {
        this.videoState.speed();
    }

    public void stop() {
        this.videoState.stop();
    }
}