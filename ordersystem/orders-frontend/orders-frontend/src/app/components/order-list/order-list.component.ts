import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { OrderService } from '../../services/order.service';
import { OrderResponseDTO } from '../../dto/order-response.dto';

@Component({
  selector: 'app-order-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './order-list.component.html',
  styleUrl: './order-list.component.css'
})
export class OrderListComponent implements OnInit {

  orders: OrderResponseDTO[] = [];

  constructor(private orderService: OrderService, private cdr: ChangeDetectorRef) {}

ngOnInit(): void {
  console.log('OrderListComponent inicializado');

  this.orderService.getAllOrders().subscribe({
    next: data => {
      console.log('Datos recibidos del backend:', data);
      this.orders = data;

      // 👇 ESTA línea es la clave
      this.cdr.detectChanges();
    },
    error: err => {
      console.error('Error llamando al backend', err);
    }
  });
}


  downloadPdf(orderId: number): void {
    this.orderService.getOrderPdf(orderId).subscribe({
      next: (blob: Blob) => {
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = `order-${orderId}.pdf`;
        a.click();
        window.URL.revokeObjectURL(url);
      },
      error: (err: unknown) => {
        console.error('Error descargando PDF', err);
      }
    });
  }

  generatePdfAsync(orderId: number): void {
    this.orderService.generatePdfAsync(orderId).subscribe({
      next: (msg: string) => {
        console.log('PDF generado:', msg);
        alert(msg);
      },
      error: (err: unknown) => {
        console.error('Error generando PDF', err);
      }
    });
  }

  trackById(index: number, order: any): number {
    return order.id;
  }

}
