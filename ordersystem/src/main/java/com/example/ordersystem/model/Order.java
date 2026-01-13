package com.example.ordersystem.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String customerName;

    @Column(nullable = false, precision = 10, scale= 2)
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CustomerType customerType;

    protected Order(){

    }

    public static Order create(
            String customerName,
            CustomerType customerType,
            BigDecimal total) {

        Order order = new Order();
        order.customerName = customerName;
        order.customerType = customerType;
        order.total = total;
        return order;
    }

    public Long getId(){
        return id;
    }

    public String getCustomerName(){
        return customerName;
    }

    public BigDecimal getTotal(){
        return total;
    }

    public CustomerType getCustomerType(){
        return customerType;
    }

}
