import { Component } from '@angular/core';
import { LifecycleDemoComponent } from
  './lifecycle-demo/lifecycle-demo.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [LifecycleDemoComponent],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {

  title: string = 'Angular Component Lifecycle Demo';

}
