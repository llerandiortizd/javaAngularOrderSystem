package com.example.ordersystem.Strategy.impl;

import com.example.ordersystem.Strategy.DiscountStrategy;

import java.math.BigDecimal;

public class NormalDiscountStrategy implements DiscountStrategy {

    @Override
    public BigDecimal applyDiscount(BigDecimal total){

        return total;

    }

}
