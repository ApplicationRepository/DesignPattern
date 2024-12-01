package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 16:11
 * @Description: ManagerLeader
 */
public class ManagerLeader extends Handler {


    public ManagerLeader() {
        super(Handler.NUM_ONE, Handler.NUM_THREE);
    }

    @Override
    protected void handleLevel(LeaveRequest leaveRequest) {
        System.out.println(leaveRequest.getName() + "请假" + leaveRequest.getDay() + "天," +
                leaveRequest.getContent() + ".");
        System.out.println("部门经理审批:同意");
    }
}
