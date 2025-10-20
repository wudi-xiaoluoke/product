package com.example.product_shop.service;

import com.example.product_shop.pojo.DTO.OrderDTO;
import com.example.product_shop.pojo.DTO.OrderPageQueryDTO;
import com.example.product_shop.pojo.DTO.ProductOrderDTO;
import com.example.product_shop.pojo.Order;
import com.example.product_shop.pojo.PageResult;
import com.example.product_shop.pojo.VO.OrderProductVO;
import com.example.product_shop.pojo.VO.OrdersVO;
import org.apache.ibatis.annotations.Delete;

import java.util.List;

public interface OrderService {
    void createOrder(com.example.product_shop.pojo.DTO.OrderDTO orderDTO);

    List<com.example.product_shop.pojo.VO.OrdersVO> getByIdOrders(long userId);

    PageResult getBYIdBusiness(OrderPageQueryDTO orderPageQueryDTO);

    // 根据订单id查询订单数据
    OrdersVO getOrderDetails(Integer orderId);

    List<Order> splitOrder(Integer userId, List<ProductOrderDTO> products, String consignee, String phone, String detail, String label, Integer isDefault);


    //根据订单id更改状态数据
    void setStatus(OrderDTO orderDTO);

    //管理员查看所有订单信息
    List<OrdersVO> saveOrders();

    //根据用户id查询用户订单
    List<OrderProductVO> saveUserOrders(Integer userid);

    //根据订单id申请取消订单
    void cancel(Integer id);
    //处理取消订单
    void orderCancel(Integer id);

    //处理退款 修改订单的状态
    void orderRefund(Integer id);

    //处理退款
    void fund(Integer id);

    List<OrdersVO> saveByProductId(Integer id);
}