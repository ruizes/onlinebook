package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.CouponDao;
import com.entity.CouponEntity;
import com.service.CouponService;
import com.service.UserCouponService;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

/**
 * 优惠卷服务实现类
 * @author
 * @email
 * @date 2025-11-05 13:30:00
 */
@Service("couponService")
public class CouponServiceImpl extends ServiceImpl<CouponDao, CouponEntity> implements CouponService {

    @Autowired
    private RedissonClient redissonClient;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private UserCouponService userCouponService;

    /**
     * 秒杀优惠卷
     * @param couponId 优惠卷ID
     * @param userId 用户ID
     * @return 是否成功
     */
    @Override
    public boolean seckillCoupon(Long couponId, Long userId) {
        // 1. 检查优惠卷是否存在
        CouponEntity coupon = this.selectById(couponId);
        if (coupon == null) {
            return false;
        }

        // 2. 检查优惠卷是否在有效期内
        Date now = new Date();
        if (now.before(coupon.getStartTime()) || now.after(coupon.getEndTime())) {
            return false;
        }

        // 3. 检查库存是否充足
        if (coupon.getStock() <= 0) {
            return false;
        }

        // 4. 检查用户是否已经领取过该优惠卷
        String userCouponKey = "coupon:user:" + userId + ":" + couponId;
        RLock userLock = redissonClient.getLock(userCouponKey);
        try {
            // 尝试获取用户锁，防止同一用户重复领取
            if (!userLock.tryLock()) {
                return false;
            }

            // 再次检查用户是否已经领取过该优惠卷（防止并发问题）
            if (userCouponService.hasClaimed(userId, couponId)) {
                return false;
            }

            // 5. 扣减库存
            String stockKey = "coupon:stock:" + couponId;
            RLock stockLock = redissonClient.getLock(stockKey);
            try {
                // 尝试获取库存锁，防止超卖
                if (!stockLock.tryLock()) {
                    return false;
                }

                // 再次检查库存（防止并发问题）
                coupon = this.selectById(couponId);
                if (coupon == null || coupon.getStock() <= 0) {
                    return false;
                }

                // 扣减库存
                coupon.setStock(coupon.getStock() - 1);
                this.updateById(coupon);

                // 6. 发送消息到RabbitMQ，异步处理后续逻辑
                rabbitTemplate.convertAndSend("coupon.seckill", couponId + "," + userId);

                return true;
            } finally {
                stockLock.unlock();
            }
        } finally {
            userLock.unlock();
        }
    }
}