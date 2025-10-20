package com.example.product_shop.service;

import com.example.product_shop.pojo.Category;
import com.example.product_shop.pojo.VO.CategoryVO;

import java.util.List;

public interface CategoryService {
    List<Category> selectCategories();

    List<CategoryVO> listAll();

    CategoryVO getByCategoryId(Integer id);
}
