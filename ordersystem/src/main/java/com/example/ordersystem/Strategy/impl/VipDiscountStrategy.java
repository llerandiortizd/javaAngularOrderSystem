package com.example.ordersystem.Strategy.impl;

import com.example.ordersystem.Strategy.DiscountStrategy;

import java.math.BigDecimal;

public class VipDiscountStrategy implements DiscountStrategy {

    private static final BigDecimal MULTIPLIER = BigDecimal.valueOf(0.8);

    @Override
    public BigDecimal applyDiscount(BigDecimal total) {
        return total.multiply(MULTIPLIER);
    }

}
