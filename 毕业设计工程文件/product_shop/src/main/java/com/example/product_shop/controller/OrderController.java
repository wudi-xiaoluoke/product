package com.example.product_shop.controller;

import com.example.product_shop.pojo.DTO.OrderDTO;
import com.example.product_shop.pojo.DTO.OrderPageQueryDTO;
import com.example.product_shop.pojo.DTO.ProductOrderDTO;
import com.example.product_shop.pojo.Order;
import com.example.product_shop.pojo.PageResult;
import com.example.product_shop.pojo.Result;
import com.example.product_shop.pojo.VO.OrderProductVO;
import com.example.product_shop.pojo.VO.OrdersVO;
import com.example.product_shop.service.OrderService;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/order")
public class OrderController {
    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    @Autowired
    private OrderService orderService;

    @GetMapping("/details/{orderId}")
    @ApiOperation("根据订单id查询订单数据")
    public OrdersVO getOreder(@PathVariable Integer orderId) {
        return orderService.getOrderDetails(orderId);
    }

    @PostMapping("/business")
    @ApiOperation("根据商家id查询订单数据")
    public Result<PageResult> getByBusinessOrders(@RequestBody OrderPageQueryDTO orderPageQueryDTO) {
        return  Result.success(orderService.getBYIdBusiness(orderPageQueryDTO));
    }

    @PostMapping("/splitOrder")
    public Map<String, Object> splitOrder(@RequestBody Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();
        try {
            if (!isValidRequest(request)) {
                response.put("code", 0);
                response.put("message", "请求体缺少必要的字段");
                return response;
            }

            Integer userId = parseUserId(request);
            if (userId == null) {
                response.put("code", 0);
                response.put("message", "userId 必须是有效的整数");
                return response;
            }

            List<ProductOrderDTO> products = convertToProductOrderDTOList(request.get("products"));
            if (products.isEmpty()) {
                response.put("code", 0);
                response.put("message", "订单中没有有效的商品");
                return response;
            }

            String consignee = (String) request.get("consignee");
            String phone = (String) request.get("phone");
            String shippingAddress = (String) request.get("shippingAddress");
            String note = (String) request.get("note");
            String label = (String) request.get("label");
            Integer isDefault = parseIsDefault(request);

            logger.info("接收到的订单请求：userId={}, products={}, consignee={}, phone={}, shippingAddress={}, note={}, label={}, isDefault={}",
                    userId, products, consignee, phone, shippingAddress, note, label, isDefault);

            List<Order> orders = orderService.splitOrder(userId, products, consignee, phone, shippingAddress, note, isDefault);
            response.put("code", 1);
            response.put("data", new HashMap<String, Object>() {{
                put("orders", orders);
            }});
        } catch (Exception e) {
            logger.error("拆分订单时出现错误", e);
            response.put("code", 0);
            response.put("message", "创建订单失败，请稍后重试");
        }
        return response;
    }

    private boolean isValidRequest(Map<String, Object> request) {
        return request.containsKey("userId") && request.containsKey("products")
                && request.containsKey("consignee") && request.containsKey("phone")
                && request.containsKey("shippingAddress") && request.containsKey("note")
                && request.containsKey("label") && request.containsKey("isDefault");
    }

    private Integer parseUserId(Map<String, Object> request) {
        String userIdStr = String.valueOf(request.get("userId"));
        try {
            return Integer.parseInt(userIdStr);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Integer parseIsDefault(Map<String, Object> request) {
        String isDefaultStr = (String) request.get("isDefault");
        return "true".equalsIgnoreCase(isDefaultStr)? 1 : 0;
    }

    private List<com.example.product_shop.pojo.DTO.ProductOrderDTO> convertToProductOrderDTOList(Object productsObj) {
        List<com.example.product_shop.pojo.DTO.ProductOrderDTO> products = new ArrayList<>();
        if (productsObj instanceof List) {
            for (Object productObj : (List<?>) productsObj) {
                if (productObj instanceof Map) {
                    com.example.product_shop.pojo.DTO.ProductOrderDTO product = new com.example.product_shop.pojo.DTO.ProductOrderDTO();
                    Map<String, Object> productMap = (Map<String, Object>) productObj;
                    try {
                        product.setProductId((Integer) productMap.get("productId"));
                        product.setNumber((Integer) productMap.get("number"));
                        product.setBusinessId((Integer) productMap.get("businessId"));
                        product.setProductPrice((Integer) productMap.get("productPrice"));
                        products.add(product);
                    } catch (NullPointerException | ClassCastException e) {
                        logger.error("转换商品信息时出错", e);
                    }
                }
            }
        }
        return products;
    }

    @PutMapping("/{orderid}/status")
    @ApiOperation("根据订单id 更新订单状态为已处理")
    public Result setStatus(@RequestBody OrderDTO orderDTO) {
        System.out.println("接收到的订单数据: " + orderDTO);
        Integer status = orderDTO.getStatus();
        if (status == null) {
            return Result.error("状态参数不能为空");
        }
        orderService.setStatus(orderDTO);
        return Result.success();
    }

    @GetMapping("/admin")
    @ApiOperation("管理员查看所有订单信息")
    public Result<List<OrdersVO>> saveOrders() {
        logger.info("Received request to get all orders");
        List<OrdersVO> OVO = orderService.saveOrders();
        return Result.success(OVO);
    }
    @GetMapping("/user/{userid}")
    @ApiOperation("根据用户id查询订单数据")
    public Result<List<OrderProductVO>> saveUserOrders(@PathVariable Integer userid){
        List<OrderProductVO> list = orderService.saveUserOrders(userid);
        return Result.success(list);
    }
    @PostMapping("/cancel/{id}")
    @ApiOperation("用户申请取消订单")
    public Result cancel(@PathVariable Integer id){
        orderService.cancel(id);
        return  Result.success();
    }
    @DeleteMapping("/delete/{id}")
    @ApiOperation("处理用户取消订单")
    public Result orderCancel(@PathVariable Integer id){
        orderService.orderCancel(id);
        return Result.success();
    }
    @PostMapping("/refund/{id}")
    @ApiOperation("处理用户退款")
    public Result Refund(@PathVariable Integer id){
        orderService.orderRefund(id);
        return Result.success();
    }
    @PutMapping("/{id}")
    @ApiOperation("根据订单来退款")
    public Result orderRefund(@PathVariable Integer id){
        orderService.fund(id);
        return Result.success();
    }
    @GetMapping("/product/{id}")
    @ApiOperation("根据商品id查询订单状态")
    public Result<List<OrdersVO>> saveByProductId(@PathVariable Integer id){
        List<OrdersVO> list = orderService.saveByProductId(id);
        return Result.success(list);
    }
}