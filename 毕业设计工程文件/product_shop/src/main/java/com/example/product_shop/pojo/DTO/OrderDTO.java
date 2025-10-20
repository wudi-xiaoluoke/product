package com.example.product_shop.pojo.DTO;

import lombok.Data;

import java.util.List;

@Data
public class OrderDTO {
    private Integer id; //ID
    private Integer businessId;//商家id
    private Integer userId;
    private String consignee;
    private String phone;
    private String detail;
    private String label;
    private Integer isDefault;
    private Integer price;
    private Integer status;
    private String shippingAddress;//发货地址
    private String note;//订单备注
    private List<ProductOrderDTO> products;
}
