package com.example.product_shop.controller;

import com.example.product_shop.constatnt.StatusConstant;
import com.example.product_shop.pojo.Business;
import com.example.product_shop.pojo.DTO.ProductDTO;
import com.example.product_shop.pojo.DTO.ProductPageQueryDTO;
import com.example.product_shop.pojo.DTO.ReduceProductDTO;
import com.example.product_shop.pojo.PageResult;
import com.example.product_shop.pojo.Product;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.VO.ProductVO;
import com.example.product_shop.service.ProductServiceImpl;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/admin/product")
@RestController
@Slf4j
@Api(tags = "商品相关接口")

public class ProductController {
    @Autowired
    private ProductServiceImpl productService;
    @PutMapping("/{productId}/reduce")
    @ApiOperation("发货操作完成扣除库存")
    public void  reduceProduct(@RequestBody ReduceProductDTO reduceProductDTO){
        productService.reduceProduct(reduceProductDTO);
    }
    @GetMapping
    @ApiOperation("查寻商品")
    public Result<List<ProductVO>> selectall(){
        List<ProductVO> selectall = productService.selectall();

        return Result.success(selectall);
    }
    @GetMapping("/list")
    @ApiOperation("查找对应商品")
    public Result<List<ProductVO>> listProduct(@RequestParam(required = false) Integer categoryId){
        List<ProductVO> products;
        if (categoryId != null) {
            products = productService.listByCategoryId(categoryId); // 根据分类 ID 过滤商品
        } else {
            products = productService.listAll(); // 获取所有商品
        }
        return Result.success(products);
    }

    @GetMapping("/{productId}")
    @ApiOperation("根据id查询商品信息")
    public Result<ProductVO> getByIdProduct(@PathVariable long productId){
        ProductVO byIdProduct = productService.getByIdProduct(productId);
        return  Result.success(byIdProduct);
    }

    @PutMapping("/{id}")
    @ApiOperation("修改商品信息")
    public Result updateProduct(@RequestBody ProductDTO productDTO){
        productService.updateProduct(productDTO);
        return Result.success();
    }
    @PostMapping
    @ApiOperation("新增商品")
    public Result save(@RequestBody ProductDTO productDTO){
        log.info("新增商品:{}",productDTO);
       productService.savewithFlavor(productDTO);
        return Result.success();
    }


    @GetMapping("/page")
    @ApiOperation("商品分页查询")
    public Result<PageResult> page(ProductPageQueryDTO productPageQueryDTO){
        log.info("商品分页查询：{}",productPageQueryDTO);
        PageResult productResult = productService.pageQuery(productPageQueryDTO);
        return Result.success(productResult);
    }

    @GetMapping("/businessid")
    @ApiOperation("根据商家id查询商品列表")
    public Result<List<ProductVO>> businessById(@RequestParam("businessId") Integer businessid){
        List<ProductVO> productVOS = productService.businessById(businessid);
        return Result.success(productVOS);
    }

    @DeleteMapping
    @ApiOperation("商品的批量删除")
    public Result delete(@RequestParam List<Long> ids){
        log.info("菜品的批量删除：{}",ids);
        productService.deleteBatch(ids);
        return Result.success();

    }
    @PostMapping("/status")
    @ApiOperation("根据id更改商品状态 0是下架 1是上架")
    public Result updateStatus(@RequestBody ProductDTO productDTO){
        productService.updateStatus(productDTO);

        return Result.success();
    }
    @DeleteMapping("/{id}")
    @ApiOperation("根据商品id删除商品")
    public Result deleteById(@PathVariable Integer id){
        productService.deleteById(id);
        return Result.success();
    }

//    @GetMapping("/{id}")
//    @ApiOperation("根据商品id查询菜品")
//    public Result<ProductVO> getById(@PathVariable Long id){
//        log.info("根据id查询商品：{}",id);
//        ProductVO productVO = productService.getByIdwithProduct(id);
//        return Result.success(productVO);
//    }
    //根据分类id查询菜品
//    @GetMapping("/list/")
//    public Result<List<ProductVO>> getIdByDishAndCategory(Long categoryId){
//        log.info("根据分类id查询菜品：{}",categoryId);
//        List<Product> byIdwithCategory = productService.getByIdwithCategory(categoryId);
//        return Result.success(byIdwithCategory);
    }


