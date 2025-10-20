package com.example.product_shop.service;

import com.example.product_shop.pojo.DTO.UserDTO;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.User;
import com.example.product_shop.pojo.VO.UserVo;

public interface UserService {


    //登录功能
    User login(UserDTO userDTO);


    //用户注册
    Result save(UserDTO userDTO);

    UserVo saveId(long id);

    void updateUser(UserDTO userDTO);

    void updateBalance(UserDTO userDTO);

    //根据id上传图片

    void updateUserAvatar(Long userId, String filePath);

    //修改密码
    void updatePassword(UserDTO userDTO);

    void payUpdateBalance(Integer id, float v);

    void deleteByIdUser(Integer id);

    String sendVerificationCode(String phone);
}
