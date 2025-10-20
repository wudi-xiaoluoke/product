package com.example.product_shop.service;

import com.example.product_shop.Mapper.CategoryMapper;
import com.example.product_shop.pojo.Category;
import com.example.product_shop.pojo.VO.CategoryVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{
    @Autowired
    CategoryMapper categoryMapper;

    @Override
    public List<Category> selectCategories() {

        return categoryMapper.selectCategories();
    }

    @Override
    public List<CategoryVO> listAll() {
        return categoryMapper.selectAll();
    }

    @Override
    public CategoryVO getByCategoryId(Integer id) {
        CategoryVO byCategoryId = categoryMapper.getByCategoryId(id);
        return byCategoryId;
    }
}
