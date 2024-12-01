package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 16:11
 * @Description: GroupLeader
 */
public class GroupLeader extends Handler {


    public GroupLeader() {
        super(0, Handler.NUM_ONE);
    }

    @Override
    protected void handleLevel(LeaveRequest leaveRequest) {
        System.out.println(leaveRequest.getName() + "请假" + leaveRequest.getDay() + "天," +
                leaveRequest.getContent() + ".");
        System.out.println("组长审批:同意");
    }
}
