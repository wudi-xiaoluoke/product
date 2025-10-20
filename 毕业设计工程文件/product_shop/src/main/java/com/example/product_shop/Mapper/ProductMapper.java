package com.example.product_shop.Mapper;

import com.example.product_shop.annotation.AutoFill;
import com.example.product_shop.enumeration.OperationType;
import com.example.product_shop.pojo.Business;
import com.example.product_shop.pojo.DTO.ProductDTO;
import com.example.product_shop.pojo.DTO.ProductPageQueryDTO;
import com.example.product_shop.pojo.Product;
import com.example.product_shop.pojo.VO.OrdersVO;
import com.example.product_shop.pojo.VO.ProductVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import org.yaml.snakeyaml.events.Event;

import java.util.List;

@Mapper
public interface ProductMapper {

    void insert(Product product);

    // 商品分页查询
    Page<ProductVO> pageQuery(ProductPageQueryDTO productPageQueryDTO);

    // 根据主键查询商品
    @Select("select * from  product_db.product where id = #{id}")
    Product getById(long id);

    // 根据商品id集合批量删除商品
    void deleteByIds(List<Long> ids);

    // 根据分类id查询商品
    List<Product> getByIdWithCategory(Product product);

    @Select("select p.id, p.name, p.category_id, p.price, p.image, p.description, p.status, p.create_time, p.update_time, p.create_user, p.update_user, c.categoryname " +
            " from product_db.product p inner join product_db.category c on p.category_id = c.id")
    List<ProductVO> selectall();

    // 根据id查询商品数据
    @Select("select *from product_db.product where id = #{productId}")
    ProductVO getBYIdProduct(long productId);

    // 更新商品数据
    @AutoFill(value = OperationType.UPDATE)
    void updateProduct(ProductDTO productDTO);

    // 根据id查询商品数据
    @Select("select p.name, p.category_id, p.price, p.image, p.description, p.status, p.create_time, p.update_time, p.create_user, p.update_user,p.business_id,c.categoryname " +
            "from product_db.product p inner join product_db.category c on p.category_id = c.id " +
            "where p.id = #{id}")
    List<ProductVO> listByCategoryId(Integer categoryId);

    // 查询所有商品信息
    @Select("select * from product_db.product ")
    List<ProductVO> listAll();

    // 查询订单表中的商品信息
    ProductVO getProductById(Long productId);

    @Select("select * from product_db.product where business_id=#{businessId}")
    List<ProductVO> selectByBusinessid(Integer businessId);

    //根据id更改商品售卖状态
    @AutoFill(value = OperationType.UPDATE)
    void updateStatus(ProductDTO productDTO);
    //发货操作 减少库存
    @AutoFill(value = OperationType.UPDATE)
    @Update("update product_db.product set number=#{number} where id=#{productId}")
    void updateNumber(@Param("productId") Integer productId, @Param("number") Integer number);

    @Delete("delete from product_db.product where id=#{id}")
    void deleteById(Integer id);


    //上传商品图片
//    void updateproductAvatar(Integer id, String filePath);

    //
    //    @Select("select p.id, p.name, p.category_id, p.price, p.image, p.description, p.status, p.create_time, p.update_time, p.create_user, p.update_user, c.categoryname " +
    //            " from product_db.product p inner join product_db.category c on p.category_id = c.id")
    //    ProductVO getByCategory(long id);
}