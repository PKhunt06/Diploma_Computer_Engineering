ng g c student



import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';

import { StudentListService } from '../student-list.service';
import { Student } from '../student';

@Component({
  selector: 'app-student',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './student.component.html',
  styleUrls: ['./student.component.css']
})
export class StudentComponent implements OnInit {

  // Local array to hold the list of students
  students: Student[] = [];

  // Dependency Injection
  constructor(private studentListService: StudentListService) {}

  ngOnInit(): void {
    this.getStudentsList();
  }

  // Get student details from the service
  getStudentsList(): void {
    this.students = this.studentListService.getInternsDetails();
  }
}
