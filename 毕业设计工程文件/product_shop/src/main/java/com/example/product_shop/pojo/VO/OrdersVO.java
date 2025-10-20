package com.example.product_shop.pojo.VO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdersVO {
//    private Integer id; // ID
//    private Integer userId;
//    private Integer businessId;
//    private String consignee;
//    private String phone;
//    private String detail;
//    private String label;
//    private String isDefault;
//    private Integer price;
//    private String status;
//    private List<ProductVO> products;
//    // 新增字段，用于存储商品 ID
//    private Integer productId;
//    // 新增字段，用于存储商品数量
//    private Integer orderNumber;
    private Integer userId;
    private String consignee;//收货人姓名
    private String phone;//手机号码
    private String detail;//详细地址
    private Integer price;//订单金额
    private Integer status;//订单状态
    private Integer id;//订单id
    private Integer productId;//商品id
    private Integer productNumber;//订单商品数量
    private Integer businessId;//商家id
    private String shippingAddress;//地址
    private String note;//订单备注

}