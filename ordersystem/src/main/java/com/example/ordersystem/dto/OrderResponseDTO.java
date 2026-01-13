package com.example.ordersystem.dto;

import java.math.BigDecimal;

public record OrderResponseDTO (

    Long id,
    String customerName,
    String customerType,
    BigDecimal total

){}
