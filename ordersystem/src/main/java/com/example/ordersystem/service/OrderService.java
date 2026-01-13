package com.example.ordersystem.service;

import com.example.ordersystem.model.Order;

import java.util.List;

public interface OrderService {

    Order createOrder(Order order);

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    byte[] generateOrderPdf(Long id);

}
