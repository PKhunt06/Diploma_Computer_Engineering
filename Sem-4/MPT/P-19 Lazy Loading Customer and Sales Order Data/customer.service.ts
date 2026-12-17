import { Injectable } from '@angular/core';
import { Customer } from './customer.interface';

@Injectable({
  providedIn: 'root'
})
export class CustomerService {

  customers: Customer[] = [
    { id: 1, name: 'Customer 1', address: 'Address 1' },
    { id: 2, name: 'Customer 2', address: 'Address 2' },
    { id: 3, name: 'Customer 3', address: 'Address 3' },
    { id: 4, name: 'Customer 4', address: 'Address 4' },
    { id: 5, name: 'Customer 5', address: 'Address 5' }
  ];

  constructor() {}

  getCustomer(): Customer[] {
    return this.customers;
  }

  getCustomerById(id: number): Customer | undefined {
    return this.customers.find(customer => customer.id === id);
  }
}
