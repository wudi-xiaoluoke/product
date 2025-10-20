package com.example.product_shop.service;

import com.example.product_shop.pojo.Business;
import com.example.product_shop.pojo.DTO.BusinessDTO;
import com.example.product_shop.pojo.DTO.authorizeDTO;
import com.example.product_shop.pojo.Result;

import java.util.List;

public interface BusinessService {
    List<Business> selectall();

    //根据id查询用户信息
    Business getById(long id);

    void update(BusinessDTO businessDTO);

    //商家登录
    Business login(BusinessDTO businessDTO);

    void updateAuthorize(authorizeDTO authorizeDTO);

    List<Business> selectByAdminId(Integer adminId);

    void cancelAuthorize(BusinessDTO businessDTO);

    // 商家注册
    void register(BusinessDTO businessDTO);
}
