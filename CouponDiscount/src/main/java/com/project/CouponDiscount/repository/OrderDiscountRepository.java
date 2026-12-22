package com.project.CouponDiscount.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.CouponDiscount.entity.OrderDiscount;

public interface OrderDiscountRepository extends JpaRepository<OrderDiscount, Long> {
    boolean existsByOrderIdAndCouponId(Long orderId, Long couponId);
}