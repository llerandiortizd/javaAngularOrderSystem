package com.example.ordersystem.config;

import com.example.ordersystem.pdf.PdfGenerator;
import com.example.ordersystem.pdf.impl.OrderPdfGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PdfConfig {

    @Bean
    public PdfGenerator pdfGenerator(){
        return new OrderPdfGenerator();
    }

}
