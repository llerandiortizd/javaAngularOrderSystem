package com.example.ordersystem.Strategy.impl;

import com.example.ordersystem.Strategy.DiscountStrategy;

import java.math.BigDecimal;

public class PremiumDiscountStrategy implements DiscountStrategy {

    private static final BigDecimal MULTIPLIER = BigDecimal.valueOf(0.9);

    @Override
    public BigDecimal applyDiscount(BigDecimal total){
        return total.multiply(MULTIPLIER);
    }

}
