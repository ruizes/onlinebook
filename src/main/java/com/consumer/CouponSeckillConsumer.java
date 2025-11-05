package com.consumer;

import com.service.UserCouponService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 优惠卷秒杀消费者
 * @author
 * @email
 * @date 2025-11-05 13:30:00
 */
@Component
@RabbitListener(queues = "coupon.seckill.queue")
public class CouponSeckillConsumer {

    @Autowired
    private UserCouponService userCouponService;

    @RabbitHandler
    public void process(String message) {
        try {
            // 解析消息内容
            String[] parts = message.split(",");
            Long couponId = Long.parseLong(parts[0]);
            Long userId = Long.parseLong(parts[1]);

            // 保存用户优惠卷
            userCouponService.saveUserCoupon(userId, couponId);

            // 这里可以添加其他逻辑，例如发送通知等
        } catch (Exception e) {
            // 处理异常，例如记录日志
            e.printStackTrace();
        }
    }
}