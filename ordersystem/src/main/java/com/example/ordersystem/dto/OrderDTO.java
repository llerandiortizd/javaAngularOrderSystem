package com.example.ordersystem.dto;

import com.example.ordersystem.model.CustomerType;

import java.math.BigDecimal;

public class OrderDTO {

    private String customerName;
    private BigDecimal total;
    private CustomerType customerType;

    public String getCustomerName(){
        return customerName;
    }

    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }

    public BigDecimal getTotal(){
        return total;
    }

    public void setTotal(BigDecimal total){
        this.total = total;
    }

    public CustomerType getCustomerType(){
        return customerType;
    }

    public void setCustomerType(CustomerType customerType){
        this.customerType = customerType;
    }

}
