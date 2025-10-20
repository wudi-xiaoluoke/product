package com.example.product_shop.pojo.DTO;

import lombok.Data;

import java.io.Serializable;
@Data
public class OrderPageQueryDTO implements Serializable {
    private int page;//页数
    private int id;//商家id
    private int pageSize;//分页大小
    private String name;//商家输入的商品名称
    private int status;//商家搜索的状态
}
