package com.dp;

import lombok.Data;

/**
 * @Author: Admin
 * @DateTime: 2024-10-22 20:43
 * @Description: SmartAppliancesFacade
 */
@Data
public class SmartAppliancesFacade {

    private Light light;
    private Tv tv;
    private AirCondition airCondition;

    public SmartAppliancesFacade() {
        light = new Light();
        tv = new Tv();
        airCondition = new AirCondition();
    }

    public void say(PowerSwitch powerSwitch) {
        if (PowerSwitch.ON == powerSwitch) {
            this.on();
        } else if (PowerSwitch.OFF == powerSwitch) {
            this.off();
        } else {
            throw new RuntimeException("Something went wrong");
        }
    }

    private void on() {
        this.light.on();
        this.tv.on();
        this.airCondition.on();
    }

    private void off() {
        this.light.off();
        this.tv.off();
        this.airCondition.off();
    }


}
