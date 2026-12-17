ng new practical-14
cd practical-14


ng generate service product
ng generate component product-listing



import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  private apiUrl = 'http://localhost:3000/api/products';

  constructor(private http: HttpClient) {}

  // Get all products
  getProducts(): Observable<any> {
    return this.http.get<any>(this.apiUrl);
  }

  // Search products
  searchProducts(keyword: string): Observable<any> {
    return this.http.get<any>(
      `${this.apiUrl}/search`,
      {
        params: { keyword: keyword }
      }
    );
  }
}
