import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AddToCartComponent } from './add-to-cart/add-to-cart.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, AddToCartComponent],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {

  addedItem: string = '';

  onItemAdded(item: string): void {
    this.addedItem = item;
  }
}
