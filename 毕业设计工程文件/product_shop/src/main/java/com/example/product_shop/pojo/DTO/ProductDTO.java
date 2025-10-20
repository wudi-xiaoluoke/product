package com.example.product_shop.pojo.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductDTO {
    private Integer id; //ID
    private String name; //商品名称
    private Integer categoryId; //分类id
    private String  categoryName; //商品分类名称
    private Integer businessId;//商家id
    private Integer price; //价格
    private String image; //图片路径
    private String description; //商品介绍
    private Integer status; //售卖状态 1 起售 0停售
    private LocalDateTime createTime;//创建时间
    private LocalDateTime updateTime;//修改时间
    private Integer createUser;//创建人id
    private Integer updateUser;//修改人id
    private Integer number;//商品数量

}
