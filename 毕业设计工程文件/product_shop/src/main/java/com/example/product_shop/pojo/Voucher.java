package com.example.product_shop.pojo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("voucher")
public class Voucher {
    private Integer id ;// 主键id
    private Integer shopId;// 商铺id
    private String title;// 代金卷标题
    private String subTitle;// 副标题
    private String rules;// 使用规则
    private Integer payValue;// 支付金额
    private Integer actualValue; // 抵扣金额
    private Integer type;// 0-普通卷 1-秒杀卷
    private Integer status;// 1-上架 2-下架 3-过期

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;// 创建时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;// 更新时间

    private Integer voucherNumber;// 优惠卷库存（改为小写）
    private LocalDateTime startTime; // 秒杀开始时间
    private LocalDateTime endTime;   // 秒杀结束时间
}
