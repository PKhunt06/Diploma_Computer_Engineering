import { Component, EventEmitter, Output } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-add-to-cart',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './add-to-cart.component.html',
  styleUrls: ['./add-to-cart.component.css']
})
export class AddToCartComponent {

  @Output() itemAdded: EventEmitter<string> = new EventEmitter<string>();

  cartItems: string[] = [];
  newItem: string = '';

  addToCart(item: string): void {

    if (item.trim() !== '') {
      this.cartItems.push(item);
      this.itemAdded.emit(item);
      this.newItem = '';
    }
  }
}
