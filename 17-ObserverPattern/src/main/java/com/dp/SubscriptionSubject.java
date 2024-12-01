package com.dp;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 19:25
 * @Description: SubscriptionSubject
 */
public class SubscriptionSubject implements Subject {

    private final List<Observer> weiXinUserList = new ArrayList<>();

    @Override
    public void attach(Observer observer) {
        weiXinUserList.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        weiXinUserList.remove(observer);
    }

    @Override
    public void notify(String message) {
        weiXinUserList.forEach(user -> user.update(message));
    }
}
