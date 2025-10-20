package com.example.product_shop.controller;

import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
import com.example.product_shop.Mapper.PayOrderMapper;
import com.example.product_shop.pojo.PayOrder;
import com.example.product_shop.service.UserService;
import com.example.product_shop.utils.PayUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

@Controller
@RequestMapping("/api/alipay")
public class PayController {
    private static final Logger logger = LoggerFactory.getLogger(PayController.class);

    @Autowired
    private PayOrderMapper payOrderMapper;
    @Autowired
    private PayUtil payUtil;
    @Autowired
    private UserService userService;

    // 新的充值接口
    @ResponseBody
    @PostMapping("/recharge")
    public String recharge(@RequestBody JSONObject jsonObject) throws AlipayApiException {
        Integer userId = jsonObject.getInteger("userId");
        Float amount = jsonObject.getFloat("amount");

        // 生成订单号
        String time = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String user = UUID.randomUUID().toString().replace("-", "").toUpperCase();
        String orderNum = time + user;

        // 保存订单信息到数据库
        PayOrder order = new PayOrder();
        order.setOrderNo(orderNum);
        order.setUserId(userId);
        order.setAmount(amount);
        try {
            payOrderMapper.insert(order);
            logger.info("订单插入成功，订单号：{}，用户 ID：{}，金额：{}", orderNum, userId, amount);
        } catch (Exception e) {
            logger.error("订单插入失败，订单号：{}，用户 ID：{}，金额：{}", orderNum, userId, amount, e);
        }

        // 调用封装好的方法（给支付宝接口发送请求）
        return payUtil.sendRequestToAlipay(orderNum, amount, "用户充值");
    }

    // 处理支付宝异步通知
    @ResponseBody
    @PostMapping("/notify")
    public String notify(@RequestParam Map<String, String> params) {
        logger.info("收到支付宝异步通知，参数：{}", params);
        try {
            // 验证签名，确保请求来自支付宝
            boolean signVerified = payUtil.verifySign(params);
            logger.info("签名验证结果：{}", signVerified);
            if (!signVerified) {
                logger.error("签名验证失败");
                return "fail";
            }

            // 获取订单号和支付金额
            String outTradeNo = params.get("out_trade_no");
            String totalAmount = params.get("total_amount");

            // 验证支付结果
            String tradeStatus = params.get("trade_status");
            if ("TRADE_SUCCESS".equals(tradeStatus)) {
                // 根据订单号查询用户 ID
                Integer id = payOrderMapper.getUserIdByOrderNo(outTradeNo);
                logger.info("根据订单号 {} 查询到的用户 ID：{}", outTradeNo, id);
                if (id != null) {
                    userService.payUpdateBalance(id, Float.parseFloat(totalAmount));
                    logger.info("用户余额更新成功，用户 ID：{}，金额：{}", id, totalAmount);
                } else {
                    logger.error("未找到订单对应的用户 ID，订单号：{}", outTradeNo);
                    return "fail";
                }

                // 返回成功响应给支付宝
                return "success";
            }
        } catch (AlipayApiException e) {
            logger.error("处理支付宝异步通知时发生异常", e);
        }

        // 支付失败或其他情况，返回失败响应给支付宝
        return "fail";
    }
}