package com.example.product_shop.pojo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private Integer id; //ID
    private Integer userId;
    private String consignee;
    private String phone;
    private String detail;
    private String label;
    private Integer isDefault;
    private Integer price;
    private Integer status;
    private Integer businessId;
    private Integer productId;
    private Integer productNumber;
    private LocalDateTime createTime;//创建时间
    private LocalDateTime updateTime;//修改时间
    private String shippingAddress;//发货地址 也可作为物流信息
    private String note;//备注
}
