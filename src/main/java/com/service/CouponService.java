package com.service;

import com.baomidou.mybatisplus.service.IService;
import com.entity.CouponEntity;

/**
 * 优惠卷服务接口
 * @author
 * @email
 * @date 2025-11-05 13:30:00
 */
public interface CouponService extends IService<CouponEntity> {

    /**
     * 秒杀优惠卷
     * @param couponId 优惠卷ID
     * @param userId 用户ID
     * @return 是否成功
     */
    boolean seckillCoupon(Long couponId, Long userId);
}