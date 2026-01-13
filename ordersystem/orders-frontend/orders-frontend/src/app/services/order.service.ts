import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { OrderResponseDTO } from '../dto/order-response.dto';

@Injectable({
  providedIn: 'root'
})
export class OrderService {

  private readonly baseUrl = 'http://localhost:8080/api/orders';

  constructor(private http: HttpClient) {}

  // ✅ GET ALL ORDERS
  getAllOrders(): Observable<OrderResponseDTO[]> {
    console.log('Llamando a:', this.baseUrl);
    return this.http.get<OrderResponseDTO[]>(this.baseUrl);
  }

  // ✅ GET PDF (SYNC)
  getOrderPdf(orderId: number): Observable<Blob> {
    return this.http.get(`${this.baseUrl}/${orderId}/pdf`, {
      responseType: 'blob'
    });
  }

  // ✅ GENERATE PDF ASYNC
  generatePdfAsync(orderId: number): Observable<string> {
    return this.http.post(
      `${this.baseUrl}/${orderId}/pdf/async`,
      {},
      { responseType: 'text' }
    );
  }
}
