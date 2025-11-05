package com.controller;

import com.entity.CouponEntity;
import com.service.CouponService;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

/**
 * 优惠卷Controller
 * @author
 * @email
 * @date 2025-11-05 13:30:00
 */
@RestController
@RequestMapping("/coupon")
public class CouponController {
    @Autowired
    private CouponService couponService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = couponService.queryPage(params);

        return R.ok().put("page", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CouponEntity coupon = couponService.selectById(id);

        return R.ok().put("coupon", coupon);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CouponEntity coupon){
        couponService.insert(coupon);

        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody CouponEntity coupon){
        couponService.updateById(coupon);

        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        couponService.deleteBatchIds(Arrays.asList(ids));

        return R.ok();
    }

    /**
     * 秒杀优惠卷
     */
    @RequestMapping("/seckill/{id}")
    public R seckill(@PathVariable("id") Long id, @RequestParam Long userId){
        boolean success = couponService.seckillCoupon(id, userId);
        if (success) {
            return R.ok();
        } else {
            return R.error("秒杀失败");
        }
    }
}