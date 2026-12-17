import { Component } from '@angular/core';
import { ProductListingComponent } from './product-listing/product-listing.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [ProductListingComponent],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {

  title: string = 'Product List Search';

}
