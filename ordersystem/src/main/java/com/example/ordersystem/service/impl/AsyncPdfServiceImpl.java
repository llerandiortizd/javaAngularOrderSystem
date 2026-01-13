package com.example.ordersystem.service.impl;

import com.example.ordersystem.service.AsyncPdfService;
import com.example.ordersystem.service.OrderService;
import com.example.ordersystem.util.PdfCache;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncPdfServiceImpl implements AsyncPdfService {

    private final OrderService orderService;

    public AsyncPdfServiceImpl(OrderService orderService){
        this.orderService = orderService;
    }

    @Override
    @Async("pdfExecutor")
    public void generatePdfAsync(Long orderId){

        PdfCache cache = PdfCache.getInstance();
        if(cache.contains(orderId)){
            System.out.println("PDF has already cached for order " + orderId);
            return;
        }

        byte[] pdf = orderService.generateOrderPdf(orderId);

        cache.store(orderId, pdf);

        System.out.println("PDF cached for order " + orderId +
                " | Thread: " + Thread.currentThread().getName());

    }

}