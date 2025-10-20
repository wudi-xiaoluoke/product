package com.example.product_shop.pojo.DTO;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BusinessDTO {
    private Integer id; //ID
    private String username;//用户名
    private String password;//用户密码
    private String image;//头像
    private String phone;//手机号
    private short gender;//性别
    private String role;//身份证号
    private Integer authentication;//认证参数
    private LocalDateTime createTime;
    private  LocalDateTime updateTime;
}
