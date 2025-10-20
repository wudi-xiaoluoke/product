package com.example.product_shop.pojo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {


        private Integer id; //ID
        private String name; //商品名称
        private Integer categoryId; //分类id
        private Integer businessId; //商家id
        private Integer price; //价格
        private String image; //图片路径
        private String description; //商品介绍
        private Integer status; //售卖状态 1 起售 0停售
        private LocalDateTime createTime;//创建时间
        private LocalDateTime updateTime;//修改时间
        private Integer createUser;//创建人id
        private Integer updateUser;//修改人id
        private Integer number;//商品数量
        private long authentication;//认证标签  0为未认证 1为认证

}
