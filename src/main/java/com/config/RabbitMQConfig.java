package com.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ配置类
 * @author
 * @email
 * @date 2025-11-05 13:30:00
 */
@Configuration
public class RabbitMQConfig {

    /**
     * 优惠卷秒杀队列
     */
    public static final String COUPON_SECKILL_QUEUE = "coupon.seckill.queue";

    /**
     * 优惠卷秒杀交换机
     */
    public static final String COUPON_SECKILL_EXCHANGE = "coupon.seckill.exchange";

    /**
     * 优惠卷秒杀路由键
     */
    public static final String COUPON_SECKILL_ROUTING_KEY = "coupon.seckill";

    /**
     * 创建队列
     * @return
     */
    @Bean
    public Queue couponSeckillQueue() {
        return new Queue(COUPON_SECKILL_QUEUE, true);
    }

    /**
     * 创建交换机
     * @return
     */
    @Bean
    public DirectExchange couponSeckillExchange() {
        return new DirectExchange(COUPON_SECKILL_EXCHANGE, true, false);
    }

    /**
     * 绑定队列和交换机
     * @return
     */
    @Bean
    public Binding couponSeckillBinding() {
        return BindingBuilder.bind(couponSeckillQueue()).to(couponSeckillExchange()).with(COUPON_SECKILL_ROUTING_KEY);
    }
}