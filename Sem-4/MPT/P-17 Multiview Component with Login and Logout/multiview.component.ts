import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-multiview',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink, RouterOutlet],
  templateUrl: './multiview.component.html',
  styleUrls: ['./multiview.component.css']
})
export class MultiviewComponent {

  loggedIn = false;
  username = '';
  password = '';

  constructor(private router: Router) {}

  login(): void {
    if (this.username === 'user' && this.password === 'password') {
      this.loggedIn = true;
      this.router.navigate(['/home']);
    } else {
      alert('Invalid Username or Password!');
    }
  }

  logout(): void {
    this.loggedIn = false;
    this.username = '';
    this.password = '';
    this.router.navigate(['/login']);
  }
}
