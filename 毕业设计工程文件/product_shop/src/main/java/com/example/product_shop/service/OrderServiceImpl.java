package com.example.product_shop.service;

import com.example.product_shop.Mapper.OrderMapper;
import com.example.product_shop.Mapper.ProductMapper;
import com.example.product_shop.Mapper.UserMapper;
import com.example.product_shop.pojo.DTO.OrderDTO;
import com.example.product_shop.pojo.DTO.OrderPageQueryDTO;
import com.example.product_shop.pojo.DTO.ProductOrderDTO;
import com.example.product_shop.pojo.Order;
import com.example.product_shop.pojo.PageResult;
import com.example.product_shop.pojo.VO.OrderProductVO;
import com.example.product_shop.pojo.VO.OrdersVO;
import com.example.product_shop.pojo.VO.ProductVO;
import com.example.product_shop.pojo.VO.UserVo;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ProductServiceImpl productService;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserServiceImp userServiceImp;

    private static final Logger logger = LoggerFactory.getLogger(OrderServiceImpl.class);

    @Autowired
    private OrderMapper orderMapper;

    @Transactional
    @Override
    public List<Order> splitOrder(Integer userId, List<ProductOrderDTO> products, String consignee, String phone, String shippingAddress, String note, Integer isDefault) {
        List<Order> orders = new ArrayList<>();
        Map<Integer, List<ProductOrderDTO>> businessProductMap = new HashMap<>();

        // 按商家 ID 分组商品
        for (ProductOrderDTO product : products) {
            businessProductMap.computeIfAbsent(product.getBusinessId(), k -> new ArrayList<>()).add(product);
        }

        // 为每个商家创建订单
        for (Map.Entry<Integer, List<ProductOrderDTO>> entry : businessProductMap.entrySet()) {
            Integer businessId = entry.getKey();
            List<ProductOrderDTO> businessProducts = entry.getValue();

            for (ProductOrderDTO product : businessProducts) {
                // 计算该商品订单的价格
                int productOrderPrice = product.getProductPrice() * product.getNumber();

                // 创建订单对象
                Order order = new Order();
                order.setUserId(userId);
                order.setBusinessId(businessId);
                order.setConsignee(consignee);
                order.setPhone(phone);
                order.setShippingAddress(shippingAddress);
                order.setNote(note);
                order.setIsDefault(isDefault);
                order.setPrice(productOrderPrice);
                order.setStatus(0); // 假设初始状态为 0
                order.setProductId(product.getProductId());
                order.setProductNumber(product.getNumber());

                logger.info("准备插入的订单信息：{}", order);

                try {
                    // 插入订单数据
                    orderMapper.createOrderFromSplit(order);
                    orders.add(order);
                } catch (Exception e) {
                    // 可以添加更详细的日志和异常处理
                    logger.error("创建订单时出现错误，订单信息: {}", order, e);
                    throw new RuntimeException("创建订单时出现错误", e);
                }
            }
        }

        return orders;
    }

    //根据订单id更改订单状态
    @Transactional
    @Override
    public void setStatus(OrderDTO orderDTO) {
        Integer status = orderDTO.getStatus();
        switch (status) {
            case 1:
                orderMapper.setStatus(orderDTO); // 处理
                break;
            case 2:
                orderMapper.statusDelivery(orderDTO); // 发货
                break;
            case 3:
                orderMapper.statusRefund(orderDTO); // 退款
                break;
            case 4:
                orderMapper.statusReturn(orderDTO); // 退货
                break;
            default:
                throw new IllegalArgumentException("不支持的订单状态: " + status);
        }
    }

    //管理员查看所有订单信息
    @Override
    public List<OrdersVO> saveOrders() {
        return orderMapper.selectOrders();
    }

    //根据用户id 查询用户订单
    @Override
    public List<OrderProductVO> saveUserOrders(Integer userid) {
        List<OrderProductVO> orderProductVOS = orderMapper.selectUserOrders(userid);
        System.out.println(orderProductVOS);
        return orderProductVOS;
    }
//根据订单id 申请取消订单
    @Override
    public void cancel(Integer id) {
        Order o = new Order();
        o.setStatus(5);
        o.setId(id);
        orderMapper.updateCancel(o);
    }
  //处理取消订单
    @Transactional
    @Override
    public void orderCancel(Integer id) {
        try {
            //通过订单id查询订单数据
            Order order = orderMapper.getorderByOrderId(id);
            Integer userId = order.getUserId();
            Integer price = order.getPrice();
            Integer productId = order.getProductId();
            Integer productNumber = order.getProductNumber();
            //更新用户余额
            UserVo userVo = userServiceImp.saveId(userId);
            Integer balance = userVo.getBalance();
            balance = price +balance;
            userMapper.payUpdateBalance(userId,balance);
            //更新商品库存
            ProductVO productVO = productService.getByIdProduct(productId);
            Integer number = productVO.getNumber();
            number = productNumber +number;
            productService.updateProductNumber(productId,number);
            //删除订单
            orderMapper.deleteByOrderId(id);
        }catch (Exception e){
            throw new RuntimeException(e);
        }


    }
//修改订单状态 申请退款
    @Override
    public void orderRefund(Integer id) {
        orderMapper.updateOrderRefund(id);
    }
  //处理订单退款
    @Transactional
    @Override
    public void fund(Integer id) {
        //先查询订单信息
        Order order = orderMapper.getorderByOrderId(id);
        Integer productId = order.getProductId();
        Integer price = order.getPrice();
        Integer userId = order.getUserId();
        Integer productNumber = order.getProductNumber();
        //再通过商品id查询商品信息
        ProductVO byIdProduct = productMapper.getBYIdProduct(productId);
        Integer number = byIdProduct.getNumber();

        //将金额返还

        //查询用户的余额
        UserVo id1 = userMapper.getId(userId);
        Integer balance = id1.getBalance();
        //将余额加算 赋值
        balance =price +balance;
        userMapper.updateBalance(userId,balance);

        //将库存增加
        //将订单商品数量与库存数量相加
        number= productNumber +number;
        productMapper.updateNumber(productId,number);
    }

    @Override
    public List<OrdersVO> saveByProductId(Integer id) {
        List<OrdersVO> list = orderMapper.saveByProductId(id);
        return list;
    }

    @Override
    public void createOrder(com.example.product_shop.pojo.DTO.OrderDTO orderDTO) {
        orderMapper.createOrder(orderDTO);
    }

    @Override
    public List<com.example.product_shop.pojo.VO.OrdersVO> getByIdOrders(long userId) {
        return orderMapper.getOrdersByUserId(userId);
    }

    @Override
    public PageResult getBYIdBusiness(OrderPageQueryDTO orderPageQueryDTO) {
        //运用pagehelper插件进行分页查询
        PageHelper.startPage(orderPageQueryDTO.getPage(), orderPageQueryDTO.getPageSize());
        Page<ProductVO> page1 = orderMapper.pageQuery(orderPageQueryDTO);
        return new PageResult(page1.getTotal(), page1.getResult());
    }

    @Override
    public OrdersVO getOrderDetails(Integer orderId) {
        return orderMapper.getOrderDetails(orderId);
    }
}