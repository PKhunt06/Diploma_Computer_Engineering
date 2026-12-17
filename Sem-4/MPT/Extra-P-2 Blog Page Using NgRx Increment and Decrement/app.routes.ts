import { Routes } from '@angular/router';

import { HomeComponent } from './features/home/home.component';
import { BlogComponent } from './features/blog/blog.component';
import { CustomcounterComponent } from './features/customcounter/customcounter.component';

export const routes: Routes = [

  {
    path: '',
    component: HomeComponent
  },

  {
    path: 'counter',
    component: CustomcounterComponent
  },

  {
    path: 'blog',
    component: BlogComponent
  }

];
