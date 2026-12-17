import { Injectable } from '@angular/core';
import { Sales } from './sales.interface';

@Injectable({
  providedIn: 'root'
})
export class CustomerSalesService {

  customerSales: Sales[] = [
    { id: 1, customerId: 1, date: '22-02-2023', amount: 30.99 },
    { id: 2, customerId: 1, date: '23-02-2023', amount: 40.99 },
    { id: 3, customerId: 1, date: '24-02-2023', amount: 50.99 },
    { id: 4, customerId: 2, date: '21-01-2023', amount: 30.99 },
    { id: 5, customerId: 2, date: '21-01-2023', amount: 30.99 },
    { id: 6, customerId: 3, date: '15-11-2022', amount: 30.99 }
  ];

  constructor() {}

  getSalesByCustomerId(customerId: number): Sales[] {
    return this.customerSales.filter(
      sales => sales.customerId === customerId
    );
  }
}
