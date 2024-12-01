package com.dp;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 15:32
 * @Description: Waiter
 */
public class Waiter {

    private final List<Command> commandList = new ArrayList<>(16);

    public void setCommand(Command command) {
        if (command == null) {
            return;
        }
        commandList.add(command);
    }

    public void orderUp() {
        System.out.println("服务员说订单来了");
        commandList.forEach(Command::execute);
        System.out.println("--------------------");
    }


}
