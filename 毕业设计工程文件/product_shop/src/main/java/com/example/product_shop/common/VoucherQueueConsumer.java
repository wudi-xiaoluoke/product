package com.example.product_shop.common;

import com.example.product_shop.Mapper.VoucherMapper;
import com.example.product_shop.Mapper.userVoucherMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Component
@EnableScheduling // 开启定时任务支持
public class VoucherQueueConsumer {

    private static final String VOUCHER_QUEUE = "queue:voucher:success";

    @Autowired
    private RedisListQueue redisListQueue;

    @Autowired
    private VoucherMapper voucherMapper;

    @Autowired
    private userVoucherMapper userVoucherMapper;

    // 定时消费消息，每100毫秒执行一次
    @Scheduled(fixedDelay = 100)
    public void consumeMessage() {
        try {
            // 阻塞式获取消息，超时时间1秒
            Object message = redisListQueue.getMessageBlocking(VOUCHER_QUEUE, 1, TimeUnit.SECONDS);

            if (message != null) {
                // 处理消息
                Map<String, Object> data = (Map<String, Object>) message;
                Long voucherId = Long.valueOf(data.get("voucherId").toString());
                Long userId = Long.valueOf(data.get("userId").toString());

                // 更新数据库库存
                voucherMapper.decrementStock(voucherId);
                // 记录用户领取记录
                userVoucherMapper.insertUserVoucher(userId, voucherId);

                System.out.println("处理秒杀成功消息：用户" + userId + "领取了券" + voucherId);
            }
        } catch (Exception e) {
            // 处理异常，避免消费者挂掉
            System.err.println("处理消息出错：" + e.getMessage());
        }
    }
}
