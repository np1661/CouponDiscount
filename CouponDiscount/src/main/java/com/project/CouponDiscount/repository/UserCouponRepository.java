package com.project.CouponDiscount.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.CouponDiscount.entity.UserCoupon;

public interface UserCouponRepository extends JpaRepository<UserCoupon, Long> {
    boolean existsByUserIdAndCouponIdAndUsedFlagTrue(Long userId, Long couponId);
}
