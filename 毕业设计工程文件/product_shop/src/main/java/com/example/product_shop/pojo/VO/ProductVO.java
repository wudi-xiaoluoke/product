package com.example.product_shop.pojo.VO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductVO implements Serializable {
    private Long id;
    // 商品名称
    private String name;
    //商品关联的商家id
    private Integer businessId;
    // 商品分类id
    private Long categoryId;
    // 商品分类名称
    private String categoryName;
    // 商品价格
    private Integer price;
    // 图片
    private String image;
    // 描述信息
    private String description;
    // 0 停售 1 起售
    private Integer status;
    // 更新时间
//    private LocalDateTime updateTime;
    // 商品数量
    private Integer number;
    private  Integer authentication;//认证标签
    // private Integer copies;
}