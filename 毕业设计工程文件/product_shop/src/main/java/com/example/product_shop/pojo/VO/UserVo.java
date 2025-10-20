package com.example.product_shop.pojo.VO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserVo {
    private Integer id; //ID
    private String username;//用户名
    private String password;//用户密码
    private String phone;//手机号
    private Integer gender;//性别
    private String idNumber;//身份证号
    private String image;//头像
    private LocalDateTime creatTime;//创建时间
    private LocalDateTime updateTime;//创建时间
    private Integer balance;//余额
}
