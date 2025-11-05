package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户优惠卷
 * @author
 * @email
 * @date 2025-11-05 13:30:00
 */
@TableName("user_coupon")
public class UserCouponEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 用户ID
     */
    private Long userId;
    /**
     * 优惠卷ID
     */
    private Long couponId;
    /**
     * 领取时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date receiveTime;
    /**
     * 使用时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date useTime;
    /**
     * 状态 0:未使用 1:已使用 2:已过期
     */
    private Integer status;

    /**
     * 设置：主键
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 获取：主键
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置：用户ID
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * 获取：用户ID
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * 设置：优惠卷ID
     */
    public void setCouponId(Long couponId) {
        this.couponId = couponId;
    }

    /**
     * 获取：优惠卷ID
     */
    public Long getCouponId() {
        return couponId;
    }

    /**
     * 设置：领取时间
     */
    public void setReceiveTime(Date receiveTime) {
        this.receiveTime = receiveTime;
    }

    /**
     * 获取：领取时间
     */
    public Date getReceiveTime() {
        return receiveTime;
    }

    /**
     * 设置：使用时间
     */
    public void setUseTime(Date useTime) {
        this.useTime = useTime;
    }

    /**
     * 获取：使用时间
     */
    public Date getUseTime() {
        return useTime;
    }

    /**
     * 设置：状态 0:未使用 1:已使用 2:已过期
     */
    public void setStatus(Integer status) {
        this.status = status;
    }

    /**
     * 获取：状态 0:未使用 1:已使用 2:已过期
     */
    public Integer getStatus() {
        return status;
    }
}