package com.example.product_shop.service;

import com.example.product_shop.pojo.Business;
import com.example.product_shop.pojo.DTO.ProductDTO;
import com.example.product_shop.pojo.DTO.ProductPageQueryDTO;
import com.example.product_shop.pojo.DTO.ReduceProductDTO;
import com.example.product_shop.pojo.PageResult;
import com.example.product_shop.pojo.Product;
import com.example.product_shop.pojo.VO.ProductVO;

import java.util.List;

public interface ProductService {
    //新增商品
    public void savewithFlavor(ProductDTO productDTO);


    //商品分页查询
    public PageResult pageQuery(ProductPageQueryDTO productPageQueryDTO);


    //商品批量删除
    void deleteBatch(List<Long> ids);

    //根据id查询来查询商品和分类数据
    List<Product> getByIdwithCategory(Integer id);

    List<ProductVO> selectall();

    ProductVO getByIdProduct(long id);

    //更新商品数据
    void updateProduct(ProductDTO productDTO);

    //根据分类id查询商品
    List<ProductVO> listByCategoryId(Integer categoryId);


    //查询商品
    List<ProductVO> listAll();

    List<ProductVO> businessById(Integer businessId);

    //更新商品的售卖状态
    void updateStatus(ProductDTO productDTO);
    //商品发货 扣除库存
    void reduceProduct(ReduceProductDTO reduceProductDTO);

    void deleteById(Integer id);

    //更新商品库存
    void updateProductNumber(Integer productId,Integer number);


    //上传商品图片
//    void updateproductAvatar(Integer id, String filePath);
}
