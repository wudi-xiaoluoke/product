package com.example.product_shop.service;

import com.example.product_shop.Exception.DeletionNotAllowedException;
import com.example.product_shop.Exception.MessageConstant;
import com.example.product_shop.Mapper.BusinessMapper;
import com.example.product_shop.Mapper.OrderMapper;
import com.example.product_shop.Mapper.ProductCategoryMapper;
import com.example.product_shop.Mapper.ProductMapper;
import com.example.product_shop.constatnt.StatusConstant;
import com.example.product_shop.pojo.Business;
import com.example.product_shop.pojo.DTO.ProductDTO;
import com.example.product_shop.pojo.DTO.ProductPageQueryDTO;
import com.example.product_shop.pojo.DTO.ReduceProductDTO;
import com.example.product_shop.pojo.Product;
import com.example.product_shop.pojo.PageResult;
import com.example.product_shop.pojo.VO.ProductVO;
import com.example.product_shop.pojo.VO.UserVo;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.yaml.snakeyaml.events.Event;

import java.util.List;
import java.util.Locale;

@Service
public class ProductServiceImpl implements ProductService{
    @Autowired
    private BusinessMapper businessMapper;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ProductCategoryMapper productCategoryMapper;
    @Autowired
    private OrderMapper orderMapper;

    public void savewithFlavor(ProductDTO productDTO) {
        Product product = new Product();
        BeanUtils.copyProperties(productDTO, product);
        //根据商家id判断是否为扶贫商品
        long businessId = productDTO.getBusinessId();
        Integer authentication = businessMapper.getBYId(businessId).getAuthentication();
        if (authentication !=0){
            product.setAuthentication(1);
            //向商品表插入数据
            productMapper.insert(product);
        }else {
            //向商品表插入数据
            productMapper.insert(product);
        }

    }

    public PageResult pageQuery(ProductPageQueryDTO productPageQueryDTO) {

        //运用pagehelper插件进行分页查询
        PageHelper.startPage(productPageQueryDTO.getPage(),productPageQueryDTO.getPageSize());
        Page<ProductVO> page = productMapper.pageQuery(productPageQueryDTO);
        return new PageResult(page.getTotal(),page.getResult());


    }

    //批量删除商品
    @Transactional
    public void deleteBatch(List<Long> ids) {

            //判断当前菜品是否能被删除--是否存在起售中
            for (long id : ids) {
                Product product = productMapper.getById(id);
                if (product.getStatus() == StatusConstant.ENABLE){
                    //当前菜品属于起售中不能删除
                    throw new DeletionNotAllowedException(MessageConstant.DISH_ON_SALE);
                }
            }
//            //判断当前菜品是否被套餐关联
//            List<Long> setmealIds = setmealDishMapper.getSetmealIdsByDishIds(ids);
//            if (setmealIds != null && setmealIds.size() > 0){
//                //当前菜品被套餐关联了不能删除
//                throw new DeletionNotAllowedException(MessageConstant.DISH_BE_RELATED_BY_SETMEAL);
//            }
            //删除菜品表中的菜品数据
//        for (Long id : ids){
//            dishMapper.deleteById(id);
//            //删除菜品关联的口味数据
//            dishFlavorMapper.deleteByDishId(id);
//        }
            //根据菜品id集合批量删除菜品数据
            productMapper.deleteByIds(ids);

//            //根据菜品id集合批量删除关联的口味数据
//            dishFlavorMapper.deleteByDishIds(ids);

        }
    //根据分类id查询查询商品
    @Override
    public List<Product> getByIdwithCategory(Integer categoryId) {
        //根据分类id查询菜品数据
//        List<Dish> dish = dishMapper.getByIdWithCategory(categoryId);

        Product product = Product.builder()
                .categoryId(categoryId)
                .status(StatusConstant.ENABLE)
                .build();
        return productMapper.getByIdWithCategory(product);
    }

    @Override
    public List<ProductVO> selectall() {
        List<ProductVO> selectall = productMapper.selectall();
        return selectall;
    }

    //根据id查询商品数据
    @Override
    public ProductVO getByIdProduct(long productId) {

        return  productMapper.getBYIdProduct(productId);
    }

    //更新商品数据
    @Override
    public void updateProduct(ProductDTO productDTO) {
        productMapper.updateProduct(productDTO);
    }

    @Override
    public List<ProductVO> listByCategoryId(Integer categoryId) {

        return productMapper.listByCategoryId(categoryId);
    }


    //查询商品
    @Override
    public List<ProductVO> listAll() {

        return  productMapper.listAll();
    }
//根据商家id查询商品列表
    @Override
    public List<ProductVO> businessById(Integer businessId) {
        List<ProductVO> productVOS = productMapper.selectByBusinessid(businessId);
        return productVOS;
    }

    @Override
    public void updateStatus(ProductDTO productDTO) {
        productMapper.updateStatus(productDTO);
    }


    public void reduceProduct(ReduceProductDTO reduceProductDTO ) {
        Integer productId = reduceProductDTO.getProductId();
        Integer number = reduceProductDTO.getNumber();
        if (productId == null || number == null) {
            throw new IllegalArgumentException("产品 ID 和扣减数量不能为 null");
        }
        ProductVO byIdProduct = productMapper.getBYIdProduct(productId);
        if (byIdProduct == null) {
            throw new RuntimeException("未找到对应的产品，产品 ID: " + productId);
        }
        Integer currentNumber = byIdProduct.getNumber();
        if (currentNumber == null) {
            throw new RuntimeException("产品库存数量为空，无法扣减，产品 ID: " + productId);
        }
        if (currentNumber < number) {
            throw new RuntimeException("库存不足，无法扣减，产品 ID: " + productId);
        }
        int newNumber = currentNumber - number;
        productMapper.updateNumber(productId, newNumber);
    }

    @Override
    @Transactional
    public void deleteById(Integer id) {
        try {
            //删除商品数据
            productMapper.deleteById(id);
            //同时删除订单数据
            orderMapper.deleteByProductId(id);
        }catch (Exception e){
            throw new RuntimeException(e);
        }

    }
    //更新商品库存
    @Override
    public void updateProductNumber(Integer productId,Integer number) {
        productMapper.updateNumber(productId,number);
    }


    //上传商品图片
//    @Override
//    public void updateproductAvatar(Integer id, String filePath) {
//        ProductVO product = productMapper.getId(id);
//        if (product != null) {
//            product.setImage(filePath); // 更新头像 URL
//            productMapper.updateByIdUser(product); // 更新数据库
//        } else {
//            throw new RuntimeException("用户不存在");
//        }
//    }
}
