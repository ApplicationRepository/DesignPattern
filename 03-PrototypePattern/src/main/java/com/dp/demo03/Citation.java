package com.dp.demo03;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author: Admin
 * @DateTime: 2024-10-14 20:24
 * @Description: Citation
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Citation implements Cloneable {

    private Student student;

    @Override
    public Citation clone() throws CloneNotSupportedException {
        return (Citation) super.clone();
    }

    public void show() {
        System.out.println(this.student.getName() + "获得奖状");
    }
}
