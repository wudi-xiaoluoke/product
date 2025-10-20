package com.example.product_shop.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserVoucher {
    private Integer id;
    private Long userId;
    private Long voucherId;
    private Integer status;
}
