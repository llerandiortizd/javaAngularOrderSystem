package com.example.ordersystem.controller;

import com.example.ordersystem.dto.OrderDTO;
import com.example.ordersystem.dto.OrderResponseDTO;
import com.example.ordersystem.mapper.OrderMapper;
import com.example.ordersystem.model.Order;
import com.example.ordersystem.service.AsyncPdfService;
import com.example.ordersystem.service.OrderService;
import com.example.ordersystem.util.PdfCache;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final AsyncPdfService asyncPdfService;

    public OrderController(OrderService service, AsyncPdfService asyncPdfService){
        this.orderService = service;
        this.asyncPdfService = asyncPdfService;
    }

    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(@RequestBody OrderDTO orderDTO){
        Order order = OrderMapper.toEntity(orderDTO);
        Order savedOrder = orderService.createOrder(order);
        OrderResponseDTO responseDTO = OrderMapper.toDto(savedOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders(){
        List <OrderResponseDTO> orders = orderService.getAllOrders()
                .stream()
                .map(OrderMapper::toDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable Long id){
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(OrderMapper.toDto(order));
    }

    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> getOrderPdf(@PathVariable Long id){
        byte[] cachedPdf = PdfCache.getInstance().retrieve(id);

        if (cachedPdf != null) {
            return ResponseEntity.ok()
                    .header("Content-Type", "application/pdf")
                    .header("Content-Disposition", "inline; filename=order.pdf")
                    .body(cachedPdf);
        }

        byte[] pdf = orderService.generateOrderPdf(id);

        PdfCache.getInstance().store(id, pdf);

        return ResponseEntity.ok()
                .header("Content-Type", "application/pdf")
                .header("Content-Disposition", "inline; filename=order.pdf")
                .body(pdf);
    }

    @PostMapping("/{id}/pdf/async")
    public ResponseEntity<String> generatePdfAsync(@PathVariable Long id){
        asyncPdfService.generatePdfAsync(id);
        return ResponseEntity.accepted().body("PDF generation started");
    }

}
