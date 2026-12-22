package com.project.CouponDiscount.dto;

import java.util.List;

import lombok.Getter;

@Getter
public class CouponResponseDTO {
	private Long orderId;
    private double totalAmount;
    private double totalDiscount;
    private double finalAmount;
    private List<String> appliedCoupons;
    
    public CouponResponseDTO(Long orderId, double totalAmount, double totalDiscount, List<String> appliedCoupons) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.totalDiscount = totalDiscount;
        this.finalAmount = totalAmount - totalDiscount;
        this.appliedCoupons = appliedCoupons;
    }
}
