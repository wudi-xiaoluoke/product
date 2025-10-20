package com.example.product_shop.controller;

import com.example.product_shop.pojo.Category;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.VO.CategoryVO;
import com.example.product_shop.service.CategoryService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yaml.snakeyaml.events.Event;

import java.util.List;

@RestController
@RequestMapping("/admin/category")
public class CategoryController {
        @Autowired
        private CategoryService categoryService;

    //查找分类
        @GetMapping("/list")
        public Result<List<CategoryVO>> listCategories() {
            List<CategoryVO> categories = categoryService.listAll();
            return Result.success(categories);
        }
    @GetMapping("/{id}")
    @ApiOperation("根据分类id查询分类信息")
    public CategoryVO getByIdCategory(@PathVariable Integer id){
        CategoryVO byCategoryId = categoryService.getByCategoryId(id);
        return byCategoryId;
    }


}
