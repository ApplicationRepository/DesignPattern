package com.dp.demo02;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 16:58
 * @Description: Context
 */
public class Context {

    public static final Open OPEN = new Open();
    public static final Close CLOSE = new Close();
    public static final Run RUN = new Run();
    public static final Stop STOP = new Stop();

    private LiftState liftState;

    public LiftState getLiftState() {
        return liftState;
    }

    public void setLiftState(LiftState liftState) {
        this.liftState = liftState;
        this.liftState.setContext(this);
    }

    public void open() {
        this.liftState.open();
    }

    public void close() {
        this.liftState.close();
    }

    public void run() {
        this.liftState.run();
    }
}
