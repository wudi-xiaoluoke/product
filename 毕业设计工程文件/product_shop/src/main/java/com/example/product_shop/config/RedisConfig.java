package com.example.product_shop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    /**
     * 修正：使用 <String, Object> 泛型，支持所有数据类型（包括Integer、JSON对象等）
     * 解决注入类型不匹配问题，同时兼容库存操作和消息队列功能
     */
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
        // 1. 创建 <String, Object> 类型的 RedisTemplate
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        // 2. 关联 Redis 连接工厂
        template.setConnectionFactory(factory);

        // 3. 配置序列化器（避免乱码，支持对象转JSON）
        StringRedisSerializer stringSerializer = new StringRedisSerializer(); // 键序列化
        GenericJackson2JsonRedisSerializer jsonSerializer = new GenericJackson2JsonRedisSerializer(); // 值序列化

        // 4. 设置键、值、哈希键、哈希值的序列化器（全面兼容）
        template.setKeySerializer(stringSerializer); // 普通键：String序列化
        template.setValueSerializer(jsonSerializer); // 普通值：JSON序列化（支持Object）
        template.setHashKeySerializer(stringSerializer); // 哈希键：String序列化
        template.setHashValueSerializer(jsonSerializer); // 哈希值：JSON序列化（支持Object）

        // 5. 初始化模板
        template.afterPropertiesSet();
        return template;
    }
}