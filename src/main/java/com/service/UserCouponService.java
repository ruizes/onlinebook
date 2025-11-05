package com.service;

import com.baomidou.mybatisplus.service.IService;
import com.entity.UserCouponEntity;

/**
 * 用户优惠卷服务接口
 * @author
 * @email
 * @date 2025-11-05 13:30:00
 */
public interface UserCouponService extends IService<UserCouponEntity> {
    /**
     * 检查用户是否已经领取过该优惠卷
     * @param userId 用户ID
     * @param couponId 优惠卷ID
     * @return 是否已经领取
     */
    boolean hasClaimed(Long userId, Long couponId);

    /**
     * 保存用户优惠卷
     * @param userId 用户ID
     * @param couponId 优惠卷ID
     * @return 是否保存成功
     */
    boolean saveUserCoupon(Long userId, Long couponId);
}