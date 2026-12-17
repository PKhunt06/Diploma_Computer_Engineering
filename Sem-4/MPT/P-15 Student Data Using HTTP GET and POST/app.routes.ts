import { Routes } from '@angular/router';
import { StudentDataComponent } from './student-data/student-data.component';
import { StudentAddComponent } from './student-add/student-add.component';

export const routes: Routes = [
  {
    path: 'student',
    component: StudentDataComponent
  },
  {
    path: 'student/add',
    component: StudentAddComponent
  },
  {
    path: '',
    redirectTo: 'student',
    pathMatch: 'full'
  }
];
