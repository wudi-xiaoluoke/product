package com.example.product_shop.Mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface userVoucherMapper {
    @Insert("insert into product_db.uservoucher "+"(user_id, voucher_id, status) " +
            "VALUES " +
            "(#{userId}, #{voucherId}, 0)")
    int insertUserVoucher(@Param("userId")Long userId,@Param("voucherId")Long voucherId);

}
