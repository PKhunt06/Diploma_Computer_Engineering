import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, FormsModule, CommonModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'P-3';

  name: string = '';
  greeting: string = '';

  greet() {
    if (this.name) {
      this.greeting = `Hello, ${this.name}!`;
    } else {
      this.greeting = 'Please enter your name.';
    }
  }
}
