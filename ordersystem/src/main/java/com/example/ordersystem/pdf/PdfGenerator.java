package com.example.ordersystem.pdf;

import com.example.ordersystem.model.Order;

public interface PdfGenerator {

    byte[] generate(Order order);

}
