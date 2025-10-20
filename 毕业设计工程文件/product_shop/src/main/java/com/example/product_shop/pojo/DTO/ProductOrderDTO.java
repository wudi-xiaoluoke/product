package com.example.product_shop.pojo.DTO;

import lombok.Data;

@Data
public class ProductOrderDTO {
    private int productId;
    private int number;
    private Integer businessId;
    private Integer productPrice;
}
