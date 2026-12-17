import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';

import { ProductService } from '../product.service';

@Component({
  selector: 'app-product-listing',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './product-listing.component.html',
  styleUrls: ['./product-listing.component.css']
})
export class ProductListingComponent implements OnInit {

  title: string = 'Product List';

  products: any[] = [];

  constructor(private productService: ProductService) {}

  ngOnInit(): void {
    this.getProducts();
  }

  // Get all products
  getProducts(): void {

    this.productService.getProducts().subscribe({
      next: (data: any) => {
        this.products = data.data;
      },
      error: (err) => {
        console.error('Error fetching products:', err);
      }
    });

  }

  // Search products
  onSearch(event: Event): void {

    const keyword = (event.target as HTMLInputElement).value;

    this.productService.searchProducts(keyword).subscribe({
      next: (data: any) => {
        this.products = data.data;
      },
      error: (err) => {
        console.error('Error searching products:', err);
      }
    });

  }
}
