package com.example.product_shop.service;

import com.example.product_shop.pojo.Admin;
import com.example.product_shop.pojo.DTO.AdminDTO;
import com.example.product_shop.pojo.DTO.ProductDTO;
import com.example.product_shop.pojo.DTO.UserDTO;
import com.example.product_shop.pojo.User;
import com.example.product_shop.pojo.VO.AdminVO;
import org.yaml.snakeyaml.events.Event;

import java.util.List;

public interface AdminService {
    AdminVO login(AdminDTO adminDTO);

    List<Admin> getShuji();

    List<User> getUser();

    void deleteBusiness(long id);

    void CreateShuji(AdminDTO adminDTO);

    AdminVO getByIdshuji(long id);

    void updateShuji(AdminDTO adminDTO);

    void deleteByIdShuji(long id);

    void updateProduct(ProductDTO productDTO);
    //根据id查询管理员信息
    AdminVO getByIdAdmin(Integer id);

    //更改管理员信息
    void updateAdmin(AdminDTO adminDTO);
}
