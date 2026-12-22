package com.project.CouponDiscount.strategy;

import com.project.CouponDiscount.entity.Coupon;

public interface DiscountStrategy {
	double applyDiscount(double totalAmount, Coupon coupon);
}
