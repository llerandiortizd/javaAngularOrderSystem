package com.example.ordersystem.service.impl;

import com.example.ordersystem.exception.OrderNotFoundException;
import com.example.ordersystem.model.Order;
import com.example.ordersystem.pdf.PdfGenerator;
import com.example.ordersystem.repository.OrderRepository;
import com.example.ordersystem.service.OrderService;
import com.example.ordersystem.util.PdfCache;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final PdfGenerator pdfGenerator;

    public OrderServiceImpl(OrderRepository orderRepository, PdfGenerator pdfGenerator){
        this.orderRepository = orderRepository;
        this.pdfGenerator = pdfGenerator;
    }

    @Override
    public Order createOrder(Order order){
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(Long id){
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(id)
                );
    }

    public byte[] generateOrderPdf(Long id){

        PdfCache cache = PdfCache.getInstance();

        if (cache.contains(id)) {
            return cache.retrieve(id);
        }

        Order order = getOrderById(id);
        byte[] pdf = pdfGenerator.generate(order);

        cache.store(id, pdf);
        return pdf;
    }

}
