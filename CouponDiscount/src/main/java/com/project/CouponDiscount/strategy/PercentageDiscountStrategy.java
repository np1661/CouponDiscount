package com.project.CouponDiscount.strategy;

import org.springframework.stereotype.Component;

import com.project.CouponDiscount.entity.Coupon;

@Component
public class PercentageDiscountStrategy implements DiscountStrategy{
	
	@Override
    public double applyDiscount(double totalAmount, Coupon coupon) {
        return totalAmount * coupon.getDiscountValue() / 100;
    }
}
