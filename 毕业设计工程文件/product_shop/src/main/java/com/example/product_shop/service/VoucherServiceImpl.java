package com.example.product_shop.service;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.product_shop.Mapper.VoucherMapper;
import com.example.product_shop.Mapper.userVoucherMapper;
import com.example.product_shop.common.RedisListQueue;
import com.example.product_shop.pojo.Voucher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.scripting.support.ResourceScriptSource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;


@Service
public class VoucherServiceImpl extends ServiceImpl<VoucherMapper, Voucher> implements VoucherService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private VoucherMapper voucherMapper;

    @Autowired
    private userVoucherMapper userVoucherMapper;

    @Autowired
    private RedisListQueue redisListQueue;

    // Lua脚本执行结果常量
    private static final Long SUCCESS = 1L;

    @Override
    public boolean save(Voucher voucher) {
        // 强制设置当前时间
        LocalDateTime now = LocalDateTime.now();
        voucher.setCreateTime(now);
        voucher.setUpdateTime(now);

        boolean result = super.save(voucher);

        // 如果是秒杀券，初始化Redis库存
        if (result && voucher.getType() == 1) {
            redisTemplate.opsForValue().set("voucher:" + voucher.getId(), voucher.getVoucherNumber());
        }
        return result;
    }

    // 抢购秒杀券
    @Override
    public boolean getVoucher(Long voucherId, Long userId) {
        // 1. 先检查Redis中是否存在该秒杀券库存
        String stockKey = "voucher:" + voucherId;
        Object stock = redisTemplate.opsForValue().get(stockKey);
        if (stock == null) {
            // 从数据库加载库存并同步到Redis
            Voucher voucher = getById(voucherId);
            if (voucher == null || voucher.getVoucherNumber() <= 0) {
                return false; // 库存不存在或已为0
            }
            redisTemplate.opsForValue().set(stockKey, voucher.getVoucherNumber());
        }

        // 2. 加载Lua脚本
        DefaultRedisScript<Long> script = new DefaultRedisScript<>();
        ClassPathResource resource = new ClassPathResource("seckill.lua");
        script.setScriptSource(new ResourceScriptSource(resource));
        script.setResultType(Long.class); // 脚本返回单个状态码

        // 3. 执行lua脚本
        Long result = redisTemplate.execute(
                script,
                Collections.emptyList(),
                String.valueOf(voucherId),
                String.valueOf(userId)
        );

        // 4. 处理执行结果
        if (result == null) {
            return false;
        }else if (result == 3){
            System.out.println("库存键不存在");
        }

        // 5. 根据状态码判断（1-成功，0-库存不足，2-已抢购）
        boolean success = result.equals(1L);
        if (success) {
            // 发送消息到队列，异步处理数据库操作
            String voucherQueue = "queue:voucher:success";
            Map<String, Object> message = new HashMap<>();
            message.put("voucherId", voucherId);
            message.put("userId", userId);
            message.put("time", System.currentTimeMillis());
            redisListQueue.sendMessage(voucherQueue, message);
        }

        return success;
    }




}
