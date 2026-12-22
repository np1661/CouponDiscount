package com.project.CouponDiscount.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.CouponDiscount.dto.CouponResponseDTO;
import com.project.CouponDiscount.entity.Coupon;
import com.project.CouponDiscount.entity.Order;
import com.project.CouponDiscount.entity.OrderDiscount;
import com.project.CouponDiscount.entity.UserCoupon;
import com.project.CouponDiscount.enums.CouponType;
import com.project.CouponDiscount.factory.DiscountStrategyFactory;
import com.project.CouponDiscount.repository.CouponRepository;
import com.project.CouponDiscount.repository.OrderDiscountRepository;
import com.project.CouponDiscount.repository.OrderRepository;
import com.project.CouponDiscount.repository.UserCouponRepository;
import com.project.CouponDiscount.strategy.DiscountStrategy;

import jakarta.transaction.Transactional;

@Service
public class CouponService {

    @Autowired
    private CouponRepository couponRepo;
    @Autowired
    private OrderRepository orderRepo;
    @Autowired
    private OrderDiscountRepository orderDiscountRepo;
    @Autowired
    private DiscountStrategyFactory strategyFactory;
    @Autowired
    private UserCouponRepository userCouponRepo;

    @Transactional
    public CouponResponseDTO applyCoupons(Long orderId, List<String> codes) {

        Order order = orderRepo.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));

        List<String> appliedCoupons = new ArrayList<>();
        double totalDiscount = 0;
        boolean percentageCouponApplied = false;
        Long userId = order.getUserId();

        for (String code : codes) {
            Coupon coupon = couponRepo.findByCodeForUpdate(code);

            if (coupon == null) {
                throw new RuntimeException("Invalid coupon: " + code);
            }

            if (coupon.getExpiryDate().isBefore(LocalDateTime.now())) {
                System.out.println("Skipping expired coupon: " + code);
                continue;
            }

            if (coupon.getMinAmount() != null && order.getTotalAmount() < coupon.getMinAmount()) {
                System.out.println("Minimum amount not met for coupon: " + code);
                continue;
            }

            if (orderDiscountRepo.existsByOrderIdAndCouponId(orderId, coupon.getId())) {
                continue;
            }

            if (coupon.getUsageLimit() <= 0) {
                System.out.println("Coupon usage limit exceeded: " + code);
                continue;
            }

            if (coupon.isSingleUse()) {
                boolean alreadyUsed = userCouponRepo.existsByUserIdAndCouponIdAndUsedFlagTrue(userId, coupon.getId());
                if (alreadyUsed) {
                    System.out.println("Coupon already used by user: " + code);
                    continue;
                }
            }

            if (coupon.getType() == CouponType.PERCENTAGE) {
                if (percentageCouponApplied) {
                    System.out.println("Multiple percentage coupons not allowed");
                    continue;
                }
                percentageCouponApplied = true;
            }
            
            DiscountStrategy strategy = strategyFactory.getStrategy(coupon.getType());
            double discount =strategy.applyDiscount(order.getTotalAmount(), coupon);

            if (discount <= 0) {
                continue;
            }

            totalDiscount += discount;

            OrderDiscount od = new OrderDiscount();
            od.setOrderId(orderId);
            od.setCouponId(coupon.getId());
            od.setDiscountApplied(discount);

            orderDiscountRepo.save(od);
            appliedCoupons.add(code);

            coupon.setUsageLimit(coupon.getUsageLimit() - 1);
            couponRepo.save(coupon);

            if (coupon.isSingleUse()) {
                UserCoupon uc = new UserCoupon();
                uc.setUserId(userId);
                uc.setCouponId(coupon.getId());
                uc.setUsedFlag(true);
                userCouponRepo.save(uc);
            }
        }

        return new CouponResponseDTO(
                orderId,
                order.getTotalAmount(),
                totalDiscount,
                appliedCoupons
        );
    }
}