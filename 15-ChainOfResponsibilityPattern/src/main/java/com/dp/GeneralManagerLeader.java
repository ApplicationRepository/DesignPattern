package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 16:11
 * @Description: GeneralManagerLeader
 */
public class GeneralManagerLeader extends Handler {


    public GeneralManagerLeader() {
        super(Handler.NUM_THREE, Handler.NUM_SEVEN);
    }

    @Override
    protected void handleLevel(LeaveRequest leaveRequest) {
        System.out.println(leaveRequest.getName() + "请假" + leaveRequest.getDay() + "天," +
                leaveRequest.getContent() + ".");
        System.out.println("总经理审批:同意");
    }
}
