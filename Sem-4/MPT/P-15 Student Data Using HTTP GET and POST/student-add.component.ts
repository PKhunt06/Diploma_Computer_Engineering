import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { StudentService } from '../student.service';

@Component({
  selector: 'app-student-add',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './student-add.component.html',
  styleUrls: ['./student-add.component.css']
})
export class StudentAddComponent {

  studentForm: FormGroup;
  submitted = false;
  errorMessage = '';

  constructor(
    private fb: FormBuilder,
    private studentService: StudentService,
    private router: Router
  ) {
    this.studentForm = this.fb.group({
      first_name: ['', [
        Validators.required,
        Validators.pattern(/^[a-zA-Z\s'-]+$/)
      ]],

      last_name: ['', [
        Validators.required,
        Validators.pattern(/^[a-zA-Z\s'-]+$/)
      ]],

      email: ['', [
        Validators.required,
        Validators.email
      ]],

      mobile: ['', [
        Validators.required,
        Validators.pattern(/^[0-9]{10}$/)
      ]]
    });
  }

  get f() {
    return this.studentForm.controls;
  }

  onSubmit(): void {
    this.submitted = true;

    if (this.studentForm.invalid) {
      return;
    }

    this.studentService.addStudent(this.studentForm.value).subscribe({
      next: () => {
        alert('Student added successfully!');
        this.router.navigate(['/student']);
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Unable to add student.';
      }
    });
  }
}
