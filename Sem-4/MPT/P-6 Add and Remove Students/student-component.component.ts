import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-student',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './student-component.component.html',
  styleUrls: ['./student-component.component.css']
})
export class StudentComponent {

  // Controls the number of student rows
  studentCount: number = 0;

  // Array of students
  students: { fname: string, lname: string, age: number }[] = [];

  // Function to update the table based on student count
  updateTable() {

    const currentLength = this.students.length;

    if (this.studentCount > currentLength) {

      for (let i = currentLength; i < this.studentCount; i++) {
        this.students.push({
          fname: '',
          lname: '',
          age: 0
        });
      }

    } else if (this.studentCount < currentLength) {

      this.students = this.students.slice(0, this.studentCount);

    }
  }

  // Function to remove a student from the list
  removeStudent(index: number) {

    this.students.splice(index, 1);

    this.studentCount = this.students.length;

  }

}
