import { Injectable } from '@angular/core';
import { Product } from './product.interface';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  products: Product[] = [
    {
      id: '1',
      name: 'Coca-Cola Classic',
      description: 'This is Coca-Cola Classic Product',
      price: 10.99,
      image: 'https://placehold.co/300x200?text=Coca-Cola'
    },
    {
      id: '2',
      name: 'Stainless Steel Water Bottle',
      description: 'This is Stainless Steel Water Bottle Product',
      price: 20.99,
      image: 'https://placehold.co/300x200?text=Water+Bottle'
    },
    {
      id: '3',
      name: 'Perfume Bottles',
      description: 'This is Perfume Bottles Product',
      price: 30.99,
      image: 'https://placehold.co/300x200?text=Perfume'
    },
    {
      id: '4',
      name: 'Men Sports Shoes Nike',
      description: 'This is Men Sports Shoes Nike Product',
      price: 40.99,
      image: 'https://placehold.co/300x200?text=Sports+Shoes'
    },
    {
      id: '5',
      name: 'Apple Smart Watch',
      description: 'This is Apple Smart Watch Product',
      price: 100.99,
      image: 'https://placehold.co/300x200?text=Smart+Watch'
    },
    {
      id: '6',
      name: 'Sony Camera',
      description: 'This is Sony Camera Product',
      price: 60.99,
      image: 'https://placehold.co/300x200?text=Sony+Camera'
    }
  ];

  constructor() {}

  getProducts(): Product[] {
    console.log('this.products === ', this.products);
    return this.products;
  }

  getProductById(id: string): Product | undefined {
    return this.products.find(product => product.id === id);
  }
}
