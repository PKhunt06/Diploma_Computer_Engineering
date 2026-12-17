import { Routes } from '@angular/router';

import { ProductPageComponent } from './product-page/product-page.component';

import { ProductDetailsComponent } from './product-details/product-details.component';

export const routes: Routes = [

  {
    path: '',
    component: ProductPageComponent
  },

  {
    path: 'product/:id',
    component: ProductDetailsComponent
  }

];
