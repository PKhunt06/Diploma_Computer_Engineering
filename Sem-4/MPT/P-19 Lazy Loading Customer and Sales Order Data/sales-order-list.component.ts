import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';

import { CustomerSalesService } from '../../customer-sales.service';
import { Sales } from '../../sales.interface';

@Component({
  selector: 'app-sales-order-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './sales-order-list.component.html',
  styleUrls: ['./sales-order-list.component.css']
})
export class SalesOrderListComponent implements OnInit {

  customerId: number = 0;
  customerSales: Sales[] = [];

  constructor(
    private route: ActivatedRoute,
    private customerSalesService: CustomerSalesService
  ) {}

  ngOnInit(): void {

    const id = this.route.snapshot.paramMap.get('customerId');

    this.customerId = Number(id);

    console.log('this.customerId === ', this.customerId);

    this.customerSales =
      this.customerSalesService.getSalesByCustomerId(this.customerId);

    console.log('this.salesOrder === ', this.customerSales);
  }
}
