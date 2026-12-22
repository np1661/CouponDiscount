package com.project.CouponDiscount.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.CouponDiscount.dto.CouponResponseDTO;
import com.project.CouponDiscount.service.CouponService;

@RestController
@RequestMapping("/coupon")
public class CouponController {
	 @Autowired
	 private CouponService service;

	 @PostMapping("/apply")
	 public ResponseEntity<CouponResponseDTO> applyCoupon(@RequestParam Long orderId,@RequestBody List<String> codes) {
	     return ResponseEntity.ok(service.applyCoupons(orderId, codes));
	 }
}
