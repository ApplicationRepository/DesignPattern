package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 16:17
 * @Description: Test
 */
public class Test {
    public static void main(String[] args) {
        LeaveRequest leaveRequest = new LeaveRequest("小李", 15.0, "身体不适");

        Handler groupLeader = new GroupLeader();
        Handler managerLeader = new ManagerLeader();
        Handler generalManagerLeader = new GeneralManagerLeader();

        groupLeader.setNextHandler(managerLeader);
        managerLeader.setNextHandler(generalManagerLeader);

        groupLeader.submit(leaveRequest);
    }
}
