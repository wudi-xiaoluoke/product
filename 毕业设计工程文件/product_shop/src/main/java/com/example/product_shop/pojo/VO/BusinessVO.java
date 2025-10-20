package com.example.product_shop.pojo.VO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BusinessVO {
    private Integer id; //ID
    private String username;//用户名
    private String password;//用户密码
    private String image;//头像
    private String phone;//手机号
    private short gender;//性别
    private String role;//身份证号
    private Integer authentication;//认证标志
}
