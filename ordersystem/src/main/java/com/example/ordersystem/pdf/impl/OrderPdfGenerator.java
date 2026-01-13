package com.example.ordersystem.pdf.impl;

import com.example.ordersystem.model.Order;
import com.example.ordersystem.pdf.PdfGenerator;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

import java.io.ByteArrayOutputStream;

public class OrderPdfGenerator implements PdfGenerator {

    @Override
    public byte[] generate(Order order){

        try {

            Document document = new Document();
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            PdfWriter.getInstance(document, out);
            document.open();

            document.add(new Paragraph("Order Summary"));
            document.add(new Paragraph("ID: " + order.getId()));
            document.add(new Paragraph("Customer: " + order.getCustomerName()));
            document.add(new Paragraph("Type: " + order.getCustomerType()));
            document.add(new Paragraph("Total: " + order.getTotal()));

            document.close();
            return out.toByteArray();

        } catch (Exception e){
            throw new RuntimeException("Error generating PDF", e);
        }

    }

}
