package com.example.product_shop.pojo.DTO;

import lombok.Data;

@Data
public class AdminDTO {
    private Integer id; //ID
    private String name;//用户名
    private String username;//用户名
    private String password;//用户密码
    private String phone;//手机号
    private String sex;//性别
    private String idNumber;//身份证号
    private String role;//身份信息
}
