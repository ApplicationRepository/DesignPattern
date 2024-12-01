package com.dp;

/**
 * @Author: Admin
 * @DateTime: 2024-11-27 19:55
 * @Description: Test
 */
public class Test {

    public static void main(String[] args) {
        MediatorStructure mediatorStructure = new MediatorStructure();

        Tenant tenant = new Tenant("李四", mediatorStructure);

        HouseOwner houseOwner = new HouseOwner("张三", mediatorStructure);

        mediatorStructure.setHouseOwner(houseOwner);
        mediatorStructure.setTenant(tenant);
        tenant.communicate("我要租房子");
        houseOwner.communicate("好的，lease");
    }
}
