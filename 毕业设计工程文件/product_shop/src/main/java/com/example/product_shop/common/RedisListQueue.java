package com.example.product_shop.common;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class RedisListQueue {

    private final RedisTemplate<String, Object> redisTemplate;

    // 构造函数注入RedisTemplate
    public RedisListQueue(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    /**
     * 发送消息到队列
     * @param queueName 队列名称
     * @param message 消息内容
     */
    public void sendMessage(String queueName, Object message) {
        // 左推消息到队列
        redisTemplate.opsForList().leftPush(queueName, message);
        // 可以给队列设置过期时间，避免长期占用内存
        redisTemplate.expire(queueName, 24, TimeUnit.HOURS);
    }

    /**
     * 从队列获取消息（非阻塞）
     * @param queueName 队列名称
     * @return 消息内容，如果没有消息返回null
     */
    public Object getMessage(String queueName) {
        // 右取消息（先进先出）
        return redisTemplate.opsForList().rightPop(queueName);
    }

    /**
     * 从队列获取消息（阻塞）
     * @param queueName 队列名称
     * @param timeout 超时时间
     * @param unit 时间单位
     * @return 消息内容，如果超时没有消息返回null
     */
    public Object getMessageBlocking(String queueName, long timeout, TimeUnit unit) {
        // 阻塞式获取消息，超时后返回null
        return redisTemplate.opsForList().rightPop(queueName, timeout, unit);
    }

    /**
     * 获取队列长度
     */
    public Long getQueueLength(String queueName) {
        return redisTemplate.opsForList().size(queueName);
    }
}
