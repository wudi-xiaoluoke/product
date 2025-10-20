package com.example.product_shop.utils;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.request.AlipayTradeQueryRequest;
import com.alipay.api.response.AlipayTradeQueryResponse;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PayUtil {
    // appid
    private final String APP_ID = "2021000147689125";
    // 应用私钥
    private final String APP_PRIVATE_KEY = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQChuDdCaMwcI8m2aHF85Dx46JPmp4x4dqYaouFzGgSQscnvqCCdQGZ6JSiQfLyp3yDDQlmycCQLNPyNANJEWGx10jKJi7PKk+FM5kJdbH+lYYuvHu2pNoSlH+VEB/Pkl3TkUzoARvnIxtEysDiEvCUks6oB2ZGcuyhuIqaRoE9iAQHOLgWFnoGf+ld5K3UO5eAJG+f/tkkKTtapQNHif+Vo2HrUe0e2EjKC/L+oMW2qRXkZiriCSzZygyXrkhunePr1SP49gJcXVjCiAePMy9UFqzV2T/LI7wz+UMYXcEpAmypTsmAn/sHW/SvjT5XN68Cynz+TO/v1uzHNTHpj1Eo3AgMBAAECggEACS1R/XPC+WnSfYZpwkOVZusT0Yf6ga+B94r8rjJwxeFA61eoGiRYbGAFcEWT0zP1QP9X5bdVZElqd3nvdK9r4DfAZGvIFRvVMi7y3yhUCgeCDLr9k5ejaVdpBDZLUdKCcJ6EcRWWAR2/K1gyrN2cYfvMDvTQvYslXTKcLzFgr9f1aGkTSmDnACbnWNl4KlVJnerB/u9d9wLklvnGAlFYeAIAq1HM700Pl2LkZAlmkmG1Ol/XrGcAoKVkP1kvic99CzgfVYTfaDoRncgLxPa2rxYIODlc1I/gDUw0U7DVSzlTw3+6bDHHoC/DN0lcByss7sZAr95EFwqFDLlYHzuNWQKBgQDuFGs5fSLVJnIkjdMsLNeRUkl2l4RHS96DeLDEyCQCV74Ga/u3UY+wsvzr3dLejxkQ63eY6RDIzCSXbTsOZz671gGmsoXAVia2t5ofXvcZXc/vc7jGipDJdwo0qtEVhPwj5uYYSzL9r9aFeDCyN+BPfF8kPvGXNdm1v8imsrU8KwKBgQCt5Gfit7m8yPmbFbEDTcCqC4hzWwXSOKHGxh4hDx1C3J46fsTLlZcHDDKBd8fnkzQktx8qmGytI/5DRiPqJRq61w7/C3tcOGBKosVG8Nxl5nKfRbvtZt0nkbiV+YR/sOiuHukydbwnJBhxNH6MipqdEE8mZ0rg1tR35+dOHGPIJQKBgQDgdAuqxVkDjx1pbPQ734LUFLoBvlMNTG/Zjv1IaE/ajZIvR7qmV5SaSAS+8gCNpmdBVl0IoiIazKtqv6Y/rAKu39HqsL/8Vrxk4q/BB6z6E0GoRHddZuGdrkbG5Iv+N8PmrRccrDjEhvQ+HNP8EUW+akjgSR9HKZO5D7hBwJWwxQKBgC721SfiPwPBs8gy34/o2/QREVU2bCgOq4Kn11NOZbS9KO7bdgMV76gznyBgXVkp5JdV7dDvQcqxQeahdumyA7oagy5Wx4Zso3UE6Qrz2lKbHrHtf4fqlCgvrw6ySRrDiNQd/RVnvt1DXmaUqukCNifdU8Mneo2m99M6iroJ6NkRAoGAZt0+TPFcDgW6wtkY1qvbTFdwpF3Zwd8SnyLEJDg43bz6GaT31/s5ylamVqlJf8ClNnxGgwXLcQEaLLYCCnHcQkR7A8o3JV/lUq15AMufsJvK+mrCBQcr/K43rwPcfYKYiFDKCD6T0Rh1O2dsQlpbTbzXWwjD1+QXZURXVjVkyng=";

    private final String CHARSET = "UTF-8";
    // 支付宝公钥
    private final String ALIPAY_PUBLIC_KEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAjeQR3HOhr5h6KtrddHwoM72MfAjADjv8IhzMZtFTRO9N4Djl22y1WLbs4lCBoe6z/Jc41vbkoHJAwQQp3BYbYo3yFNQY1NP950frdzl6SF14Nimi73HdTFp2U81F6JYqXjOXwdckagiH4o/nNS/bUmpp/rK2ZCdj8s7e9V0gX7iz7CGLzn1k1cduj3kzFlxnZiAgRV5RJKK+MLa5CQhDp2Oxe2ALy1+5o5aGYbdSuFiP6fhaG86/4SirIdfe4a52CDxXRp40zv9Lc8uYnfOyWL32vvcVUAqqEGaCWnGHM4ouli+Ytf6SUsywCrfhac1z5vNqXDGKLJWkrRJzHdxNKwIDAQAB";
    // 这是沙箱接口路径,正式路径为https://openapi.alipay.com/gateway.do
    private final String GATEWAY_URL = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
    private final String FORMAT = "JSON";
    // 签名方式
    private final String SIGN_TYPE = "RSA2";
    // 支付宝异步通知路径,付款完毕后会异步调用本项目的方法,必须为公网地址
    private final String NOTIFY_URL = "http://ininrs.natappfree.cc/api/alipay/notify";
    // 支付宝同步通知路径,也就是当付款完毕后跳转本项目的页面,可以不是公网地址
    private final String RETURN_URL = "http://localhost:8081/home/profile";
    private AlipayClient alipayClient = null;

    // 支付宝官方提供的接口
    public String sendRequestToAlipay(String outTradeNo, Float totalAmount, String subject) throws AlipayApiException {
        // 获得初始化的AlipayClient
        alipayClient = new DefaultAlipayClient(GATEWAY_URL, APP_ID, APP_PRIVATE_KEY, FORMAT, CHARSET, ALIPAY_PUBLIC_KEY, SIGN_TYPE);

        // 设置请求参数
        AlipayTradePagePayRequest alipayRequest = new AlipayTradePagePayRequest();
        alipayRequest.setReturnUrl(RETURN_URL);
        alipayRequest.setNotifyUrl(NOTIFY_URL);

        // 商品描述（可空）
        String body = "";
        alipayRequest.setBizContent("{\"out_trade_no\":\"" + outTradeNo + "\","
                + "\"total_amount\":\"" + totalAmount + "\","
                + "\"subject\":\"" + subject + "\","
                + "\"body\":\"" + body + "\","
                + "\"product_code\":\"FAST_INSTANT_TRADE_PAY\"}");

        // 请求
        String result = alipayClient.pageExecute(alipayRequest).getBody();
        System.out.println("返回的结果是：" + result);
        return result;
    }

    // 通过订单编号查询
    public String query(String id) {
        AlipayTradeQueryRequest request = new AlipayTradeQueryRequest();
        com.alibaba.fastjson.JSONObject bizContent = new com.alibaba.fastjson.JSONObject();
        bizContent.put("out_trade_no", id);
        request.setBizContent(bizContent.toString());
        AlipayTradeQueryResponse response = null;
        String body = null;
        try {
            response = alipayClient.execute(request);
            body = response.getBody();
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
        if (response.isSuccess()) {
            System.out.println("调用成功");
        } else {
            System.out.println("调用失败");
        }
        return body;
    }

    // 签名验证方法
    public boolean verifySign(Map<String, String> params) throws AlipayApiException {
        return AlipaySignature.rsaCheckV1(params, ALIPAY_PUBLIC_KEY, CHARSET, SIGN_TYPE);
    }
}