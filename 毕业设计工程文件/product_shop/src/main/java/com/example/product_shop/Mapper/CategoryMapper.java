package com.example.product_shop.Mapper;

import com.example.product_shop.pojo.Category;
import com.example.product_shop.pojo.VO.CategoryVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CategoryMapper {
    @Select("select * from product_db.category")
    List<Category> selectCategories();

    //查找分类id
    @Select("select id, categoryname from product_db.category")
    List<CategoryVO> selectAll();
@Select("select * from product_db.category where id=#{id}")
    CategoryVO getByCategoryId(Integer id);
}
