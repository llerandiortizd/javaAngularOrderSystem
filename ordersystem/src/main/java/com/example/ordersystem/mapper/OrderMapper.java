package com.example.ordersystem.mapper;

import com.example.ordersystem.dto.OrderDTO;
import com.example.ordersystem.dto.OrderResponseDTO;
import com.example.ordersystem.model.Order;

public class OrderMapper {

    public static Order toEntity(OrderDTO dto){
        return Order.create(
                dto.getCustomerName(),
                dto.getCustomerType(),
                dto.getTotal()
        );
    }

    public static OrderResponseDTO toDto(Order order){
        return new OrderResponseDTO(
                order.getId(),
                order.getCustomerName(),
                order.getCustomerType().name(),
                order.getTotal()
        );
    }

}
