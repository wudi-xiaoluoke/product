package com.example.product_shop.pojo.VO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

//用于返回订单数据和订单商品表的数据
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderProductVO {
    private Integer userId;
    private String consignee;//收货人姓名
    private String phone;//手机号码
    private String shippingAddress;//详细地址
    private Integer price;//订单金额
    private Integer status;//订单状态
    private Integer id;//订单id
    private String note;//订单备注
    private Integer productNumber;//订单商品数量
    private String productName;//商品名称
    private Integer productPrice;//商品价格
    private String productImage;//商品图片
    private String productDescription;//商品介绍
    private Integer productId;//商品id
    private Integer businessId;//商家id
}