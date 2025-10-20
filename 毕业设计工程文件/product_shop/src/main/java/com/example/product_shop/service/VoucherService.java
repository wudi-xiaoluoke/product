package com.example.product_shop.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.product_shop.pojo.Voucher;


public interface VoucherService extends IService<Voucher> {
    boolean save(Voucher voucher);
    //抢购秒杀卷
    boolean getVoucher(Long vouCherId,Long userId);
}
