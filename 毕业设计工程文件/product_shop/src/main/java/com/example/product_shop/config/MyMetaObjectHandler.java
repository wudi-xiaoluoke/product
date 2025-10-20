package com.example.product_shop.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;




    // 必须加@Component，让Spring扫描到该处理器
    @Component
    public class MyMetaObjectHandler implements MetaObjectHandler {

        // 插入数据时执行的填充逻辑
        @Override
        public void insertFill(MetaObject metaObject) {
            // 填充createTime：插入时设置为当前时间
            this.strictInsertFill(
                    metaObject,
                    "CreateTime", // 实体类中的字段名（驼峰命名：CreateTime）
                    LocalDateTime.class,
                    LocalDateTime.now() // 填充值：当前时间
            );

            // 填充updateTime：插入时也设置为当前时间（与createTime一致）
            this.strictInsertFill(
                    metaObject,
                    "UpdateTime",
                    LocalDateTime.class,
                    LocalDateTime.now()
            );
        }

        // 更新数据时执行的填充逻辑
        @Override
        public void updateFill(MetaObject metaObject) {
            // 填充updateTime：更新时设置为当前时间
            this.strictUpdateFill(
                    metaObject,
                    "UpdateTime",
                    LocalDateTime.class,
                    LocalDateTime.now()
            );
        }
    }
