package com.example.ordersystem.factory;

import com.example.ordersystem.Strategy.DiscountStrategy;
import com.example.ordersystem.Strategy.impl.NormalDiscountStrategy;
import com.example.ordersystem.Strategy.impl.PremiumDiscountStrategy;
import com.example.ordersystem.Strategy.impl.VipDiscountStrategy;
import com.example.ordersystem.model.CustomerType;

public class DiscountStrategyFactory {

    public static DiscountStrategy getStrategy(CustomerType type){

        return switch(type){
            case PREMIUM -> new PremiumDiscountStrategy();
            case VIP -> new VipDiscountStrategy();
            default -> new NormalDiscountStrategy();
        };

    }

}
