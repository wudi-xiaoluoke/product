package com.example.product_shop.pojo;

import lombok.Data;

@Data
public class PayOrder {
    private String orderNo;
    private Integer userId;
    private Float amount;
}
