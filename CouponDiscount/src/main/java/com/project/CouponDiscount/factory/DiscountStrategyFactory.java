package com.project.CouponDiscount.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.project.CouponDiscount.enums.CouponType;
import com.project.CouponDiscount.strategy.ConditionalDiscountStrategy;
import com.project.CouponDiscount.strategy.DiscountStrategy;
import com.project.CouponDiscount.strategy.FlatDiscountStrategy;
import com.project.CouponDiscount.strategy.PercentageDiscountStrategy;

@Component
public class DiscountStrategyFactory {
	@Autowired
    private FlatDiscountStrategy flat;

    @Autowired
    private PercentageDiscountStrategy percentage;

    @Autowired
    private ConditionalDiscountStrategy conditional;
    
    public DiscountStrategy getStrategy(CouponType type) {
        switch (type) {
            case FLAT:
                return flat;
            case PERCENTAGE:
                return percentage;
            case CONDITIONAL:
                return conditional;
            default:
                throw new RuntimeException("Invalid type");
        }
    }
}
