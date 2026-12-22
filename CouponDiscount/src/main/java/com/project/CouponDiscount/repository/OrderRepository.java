package com.project.CouponDiscount.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.CouponDiscount.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{
}
