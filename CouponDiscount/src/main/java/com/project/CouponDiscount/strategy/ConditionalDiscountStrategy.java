package com.project.CouponDiscount.strategy;

import org.springframework.stereotype.Component;

import com.project.CouponDiscount.entity.Coupon;

@Component
public class ConditionalDiscountStrategy implements DiscountStrategy{
	@Override
    public double applyDiscount(double totalAmount, Coupon coupon) {
        if (totalAmount > 1000) {
            return 200;
        }
        return 0;
    }
}
