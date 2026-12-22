package com.project.CouponDiscount.strategy;

import org.springframework.stereotype.Component;

import com.project.CouponDiscount.entity.Coupon;

@Component
public class FlatDiscountStrategy implements DiscountStrategy{
	 @Override
	 public double applyDiscount(double totalAmount, Coupon coupon) {
	     return Math.min(coupon.getDiscountValue(), totalAmount);
	 }
}
