package com.example.product_shop.Mapper;

import com.example.product_shop.annotation.AutoFill;
import com.example.product_shop.enumeration.OperationType;
import com.example.product_shop.pojo.DTO.OrderDTO;
import com.example.product_shop.pojo.DTO.OrderPageQueryDTO;
import com.example.product_shop.pojo.Order;
import com.example.product_shop.pojo.VO.OrderProductVO;
import com.example.product_shop.pojo.VO.OrdersVO;
import com.example.product_shop.pojo.VO.ProductVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Mapper
public interface OrderMapper {
@AutoFill(value = OperationType.INSERT)
    @Insert("INSERT INTO product_db.orders (user_id, business_id, consignee, phone,  is_default, price, status, product_id, product_number,shipping_address,note) VALUES (#{userId}, #{businessId}, #{consignee}, #{phone}, #{isDefault}, #{price}, #{status}, #{productId}, #{productNumber},#{shippingAddress},#{note})")
    void createOrderFromSplit(Order order);

    @Insert("INSERT INTO product_db.orders (user_id, business_id, consignee, phone, detail, label, is_default, price, status) VALUES (#{userId}, #{businessId}, #{consignee}, #{phone}, #{detail}, #{label}, #{isDefault}, #{price}, #{status})")
    void createOrder(OrderDTO orderDTO);

    @Select("SELECT o.*, p.id as product_id, p.name as product_name, p.image as product_image, p.price as product_price, p.image " +
            "FROM product_db.orders o " +
            "LEFT JOIN product_db.product p ON o.product_id = p.id " +
            "WHERE o.user_id = #{userId} AND (o.status = #{status} OR #{status} IS NULL)")
    List<OrdersVO> getOrdersByUserIdWithQuantity(long userId, Integer status);

    @Select("SELECT LAST_INSERT_ID()")
    Integer getLastInsertId();

    // 根据用户id查询订单数据
    List<OrdersVO> getOrdersByUserId(long userId);

    // 获取商品信息
    List<Long> getProductIdsByOrderId(Integer id);

    // 根据商家id查询订单数据
    List<OrdersVO> getByIdBusiness(Integer businessId);

    // 根据订单id查询订单数据
    @Select("select * from product_db.orders where id=#{orderId}")
    OrdersVO getOrderDetails(Integer orderId);

    //根据订单id更改订单状态
    @Update("update product_db.orders set status=#{status}  where id=#{id} ")
    void setStatus(OrderDTO orderDTO);

    //修改订单状态为发货
    @AutoFill(value = OperationType.UPDATE)
    @Update("update product_db.orders set status=#{status} ,shipping_address =#{shippingAddress} where id=#{id} ")
    void statusDelivery(OrderDTO orderDTO);

    //退款
    @AutoFill(value = OperationType.UPDATE)
    @Update("update product_db.orders set status=#{status} where id=#{id} ")
    void statusRefund(OrderDTO orderDTO);

    //退货
    @AutoFill(value = OperationType.UPDATE)
    @Update("update product_db.orders set status=#{status} where id=#{id} ")
    void statusReturn(OrderDTO orderDTO);

    Page<ProductVO> pageQuery(OrderPageQueryDTO orderPageQueryDTO);

    @Select("select * from product_db.orders ")
    List<OrdersVO> selectOrders();

    @Select("select o.*,p.name as productName,p.price as productPrice,p.image as productImage,p.description as productDescription " +
            "from product_db.orders o inner join product_db.product p  on o.product_id=p.id " +
            "where o.user_id=#{userid} ")
    List<OrderProductVO> selectUserOrders ( Integer userid);

    //根据用户id删除关于该用户的订单
    @Delete("delete from product_db.orders where user_id=#{userid}")
    void deleteByIdUser(int userid);

    //用户发起取消订单请求
    @AutoFill(value = OperationType.UPDATE)
    @Update("update product_db.orders set status=#{status} where id =#{id}")
    void updateCancel(Order o);

    @Select("select * from product_db.orders where id = #{id}")
    Order getorderByOrderId(Integer id);

    //根据订单id删除订单数据
    @Delete("delete from product_db.orders where id =#{id}")
    void deleteByOrderId(Integer id);
//更新订单状态为 申请退款
@AutoFill(value = OperationType.UPDATE)
    @Update("update product_db.orders set status = 6 where id =#{id}")
    void updateOrderRefund(Integer id);

    @Select("select status from product_db.orders where product_id=#{id}")
    List<OrdersVO> saveByProductId(Integer id);

    //根据商品id删除订单数据
    @Delete("delete from  product_db.orders where product_id=#{id}")
    void deleteByProductId(Integer id);
}