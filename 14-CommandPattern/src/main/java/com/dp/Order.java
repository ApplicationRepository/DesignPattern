package com.dp;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author: Admin
 * @DateTime: 2024-11-24 15:22
 * @Description: Order
 */
public class Order {

    //餐桌号码
    private Integer diningTable;

    //餐品和份数
    private Map<String, Integer> foodDir = new HashMap<>(16);

    public Integer getDiningTable() {
        return diningTable;
    }

    public void setDiningTable(Integer diningTable) {
        this.diningTable = diningTable;
    }

    public Map<String, Integer> getFoodDir() {
        return foodDir;
    }

    public void setFood(String name, Integer num) {
        foodDir.put(name, num);
    }
}
