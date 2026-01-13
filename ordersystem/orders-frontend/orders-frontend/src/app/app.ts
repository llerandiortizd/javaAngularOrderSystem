import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { OrderListComponent } from './components/order-list/order-list.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    CommonModule,
    OrderListComponent
  ],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {}
