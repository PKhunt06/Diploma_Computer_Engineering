import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { FilterPipe } from '../filter-pips.pipe';

@Component({
  selector: 'app-product-list',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    FilterPipe
  ],
  templateUrl: './product-list.component.html',
  styleUrls: ['./product-list.component.css']
})
export class ProductListComponent {

  searchText: string = '';

  title: string = 'Product List';

  products: any[] = [
    {
      id: 1,
      name: 'Cococola Classic',
      purchaseDate: new Date('2022-01-01'),
      price: 10.99,
      imageUrl: 'https://cdn.uengage.io/uploads/18085/image-381513-1685703917.jpeg'
    },
    {
      id: 2,
      name: 'Stainless steel water bottle',
      purchaseDate: new Date('2022-02-01'),
      price: 20.99,
      imageUrl: 'https://m.media-amazon.com/images/I/41UaKcWbhSL.jpg'
    },
    {
      id: 3,
      name: 'Perfume bottles vector',
      purchaseDate: new Date('2022-03-01'),
      price: 30.99,
      imageUrl: 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSumwiBMFmEVP-5eVpdwHbNm8AX5eToVVNHmDnqIS3VK4tEy31iKxA9S6zE0SKOwQWYPto&usqp=CAU'
    },
    {
      id: 4,
      name: 'Men Sports Shoes Nike',
      purchaseDate: new Date('2022-04-01'),
      price: 40.99,
      imageUrl: 'https://encrypted-tbn0.gstatic.com/shopping?q=tbn:ANd9GcTICAyGV4UxbnsSJvNs51_HW-IOYKNt8kYCIhAYdckAukA-DpvNPKavdBGvEWocNIVTs-mdZNNgDiCkUDQyR8pUkm6RyG0l1xeJF3LcZpI4CshCx0JJ6ML2hQ'
    },
    {
      id: 5,
      name: 'Apple Smart Watch',
      purchaseDate: new Date('2022-05-01'),
      price: 100.99,
      imageUrl: 'https://encrypted-tbn1.gstatic.com/shopping?q=tbn:ANd9GcTZW90cyCMSEXO3FJ9u9P261IyLwJ77QkGCTH8c84suBQTXqYSge8QsysJZ4QvPbR5kj9OtKjj1hdbOIsnqzYuveBilXeg-Ir5zEY4hUSzS3DMTWow6IMZXbg'
    },
    {
      id: 6,
      name: 'Sony Camera',
      purchaseDate: new Date('2022-06-01'),
      price: 60.99,
      imageUrl: 'https://img2.gadgetsnow.com/gd/images/products/additional/large/G401887_View_1/electronics/digital-cameras/sony-a7-iii-full-frame-mirrorless-interchangeable-lens-camera-with-28-70mm-f3-5-5-6-oss-lens-.jpg'
    }
  ];

}
