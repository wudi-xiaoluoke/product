package com.example.product_shop.Mapper;

import com.example.product_shop.pojo.PayOrder;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface PayOrderMapper {
    // 插入订单信息
    @Insert("insert into product_db.payorder (orderNO, userId, amount) values (#{orderNo}, #{userId}, #{amount})")
    void insert(PayOrder order);

    // 根据订单号查询用户 ID
    @Select("select userId from product_db.payorder where orderNO = #{orderNo}")
    Integer getUserIdByOrderNo(String orderNo);
}
