package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.UserCouponDao;
import com.entity.UserCouponEntity;
import com.service.UserCouponService;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 用户优惠卷服务实现类
 * @author
 * @email
 * @date 2025-11-05 13:30:00
 */
@Service("userCouponService")
public class UserCouponServiceImpl extends ServiceImpl<UserCouponDao, UserCouponEntity> implements UserCouponService {

    /**
     * 检查用户是否已经领取过该优惠卷
     * @param userId 用户ID
     * @param couponId 优惠卷ID
     * @return 是否已经领取
     */
    @Override
    public boolean hasClaimed(Long userId, Long couponId) {
        int count = this.selectCount(new EntityWrapper<UserCouponEntity>()
                .eq("user_id", userId)
                .eq("coupon_id", couponId));
        return count > 0;
    }

    /**
     * 保存用户优惠卷
     * @param userId 用户ID
     * @param couponId 优惠卷ID
     * @return 是否保存成功
     */
    @Override
    public boolean saveUserCoupon(Long userId, Long couponId) {
        UserCouponEntity userCoupon = new UserCouponEntity();
        userCoupon.setUserId(userId);
        userCoupon.setCouponId(couponId);
        userCoupon.setReceiveTime(new Date());
        userCoupon.setStatus(0); // 0:未使用
        return this.insert(userCoupon);
    }
}