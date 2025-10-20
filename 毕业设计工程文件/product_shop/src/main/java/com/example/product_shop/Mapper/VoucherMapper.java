package com.example.product_shop.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.product_shop.pojo.Voucher;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface VoucherMapper extends BaseMapper<Voucher> {
    @Select("select id from product_db.voucher ")
     Integer getvoucherid();

    @Select("select voucher_number from product_db.voucher")
    Integer getvoucherNumber(Long voucherId);

    //根据秒杀卷id 扣减库存
    @Update("update product_db.voucher set voucher_number = voucher_number - 1 where id =#{voucherId} and voucher_number >0 ")
    int decrementStock(Long voucherId);
}
