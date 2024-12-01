package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 15:59
 * @Description: LeaveRequest
 */
public class LeaveRequest {

    private String name;
    private Double day;
    private String content;


    public LeaveRequest(String name, Double day, String content) {
        this.name = name;
        this.day = day;
        this.content = content;
    }

    public String getName() {
        return name;
    }

    public Double getDay() {
        return day;
    }

    public String getContent() {
        return content;
    }
}
