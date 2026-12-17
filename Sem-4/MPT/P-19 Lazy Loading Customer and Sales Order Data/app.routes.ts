import { Routes } from '@angular/router';

export const routes: Routes = [

  {
    path: '',
    redirectTo: 'customer',
    pathMatch: 'full'
  },

  {
    path: 'customer',
    loadChildren: () =>
      import('./customer/customer.module')
        .then(m => m.CustomerModule)
  },

  {
    path: 'customer/:customerId/sales-order',
    loadChildren: () =>
      import('./sales-order/sales-order.module')
        .then(m => m.SalesOrderModule)
  }

];
