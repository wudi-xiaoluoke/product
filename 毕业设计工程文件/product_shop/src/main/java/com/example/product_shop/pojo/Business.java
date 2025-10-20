package com.example.product_shop.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

//商家表
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Business {
    private Integer id; //ID
    private String username;//用户名
    private String password;//用户密码
    private String image;//头像
    private String phone;//手机号
    private short gender;//性别
    private String role;//身份证号
    private Integer authentication;//认证标志
    private  LocalDateTime creatTime;
    private  LocalDateTime updateTime;
}
