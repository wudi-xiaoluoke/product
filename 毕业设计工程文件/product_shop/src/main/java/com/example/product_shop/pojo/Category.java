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
public class Category {
    private Integer id; //ID
    private String categoryName; //分类名称
    private Integer status; //售卖状态 1 起售 0停售
    private LocalDateTime createTime;//创建时间
    private LocalDateTime updateTime;//修改时间
    private Integer createUser;//创建人id
    private Integer updateUser;//修改人id
}
