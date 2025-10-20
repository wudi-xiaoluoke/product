package com.example.product_shop.pojo;

import lombok.Data;

//支付宝的支付配置
//用于前端用户充值金额
@Data
// 该类用于封装用户充值请求的数据
public class RechargeModel {
    // 用户 ID
    private String userId;
    // 充值金额
    private float amount;




    @Override
    public String toString() {
        return "RechargeModel{" +
                "userId='" + userId + '\'' +
                ", amount=" + amount +
                '}';
    }
}
