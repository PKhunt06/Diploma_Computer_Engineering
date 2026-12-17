import { Component } from '@angular/core';
import { FacultyFormComponent } from './faculty-form/faculty-form.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    FacultyFormComponent
  ],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {

  title = 'Faculty Form';

}
