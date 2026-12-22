package com.project.CouponDiscount.entity;

import java.time.LocalDateTime;

import com.project.CouponDiscount.enums.CouponType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "coupons")
@Getter
@Setter
public class Coupon {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    
    @Enumerated(EnumType.STRING)
    private CouponType type;
    
    private double discountValue;
    private LocalDateTime expiryDate;
    private int usageLimit;
    private boolean singleUse;
    private Double minAmount;
}
