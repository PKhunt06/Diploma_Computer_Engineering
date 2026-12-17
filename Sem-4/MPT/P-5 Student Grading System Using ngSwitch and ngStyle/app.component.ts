import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    RouterOutlet,
    FormsModule,
    CommonModule
  ],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {

  title: string = "Student Grading System";

  students = [
    {
      name: 'John',
      maths: 90,
      science: 85,
      english: 92,
      total: 267,
      grade: 'A+'
    },
    {
      name: 'Jane',
      maths: 80,
      science: 75,
      english: 85,
      total: 240,
      grade: 'A'
    },
    {
      name: 'Tom',
      maths: 70,
      science: 80,
      english: 75,
      total: 225,
      grade: 'B'
    },
    {
      name: 'Lisa',
      maths: 65,
      science: 70,
      english: 80,
      total: 215,
      grade: 'C'
    }
  ];

}
