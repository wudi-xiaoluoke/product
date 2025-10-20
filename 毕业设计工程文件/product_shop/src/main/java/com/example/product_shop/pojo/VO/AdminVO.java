package com.example.product_shop.pojo.VO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminVO {
    private Integer id; //ID
    private String name;//用户名
    private String username;//用户名
    private String password;//用户密码
    private String phone;//手机号
    private Integer sex;//性别
    private String idNumber;//身份证号
    private String role;//身份信息

    private String token;//JWT令牌
}
