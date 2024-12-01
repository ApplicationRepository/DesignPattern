package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 16:01
 * @Description: Handler
 */
public abstract class Handler {

    protected final static Integer NUM_ONE = 1;
    protected final static Integer NUM_THREE = 3;
    protected final static Integer NUM_SEVEN = 7;


    private final int numStart;
    private int numEnd;

    private Handler nextHandler;


    public Handler(int numStart) {
        this.numStart = numStart;
    }

    public Handler(int numStart, int numEnd) {
        this.numStart = numStart;
        this.numEnd = numEnd;
    }

    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    protected abstract void handleLevel(LeaveRequest leaveRequest);

    public final void submit(LeaveRequest leaveRequest) {
        handleLevel(leaveRequest);
        if (this.nextHandler != null && leaveRequest.getDay() > this.numEnd) {
            this.nextHandler.submit(leaveRequest);
        } else {
            System.out.println("流程结束");
        }
    }

}
