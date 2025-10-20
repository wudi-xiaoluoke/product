package com.example.product_shop.pojo.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Integer id; //ID
    private String username;//用户名
    private String password;//用户密码
    private String phone;//手机号
    private Integer gender;//性别
    private String idNumber;//身份证号
    private String image;//头像
    private Integer balance;//余额
    private String newPassword;//新密码
    private Integer newBalance;//新余额
    private LocalDateTime createTime;//创建时间
    private LocalDateTime updateTime;//创建时间
}
