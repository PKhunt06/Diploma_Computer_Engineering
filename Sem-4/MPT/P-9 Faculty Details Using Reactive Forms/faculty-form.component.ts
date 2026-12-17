import { Component, OnInit } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  Validators,
  ReactiveFormsModule
} from '@angular/forms';

import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-faculty-form',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule
  ],
  templateUrl: './faculty-form.component.html',
  styleUrls: ['./faculty-form.component.css']
})
export class FacultyFormComponent implements OnInit {

  facultyForm!: FormGroup;

  constructor(private formBuilder: FormBuilder) { }

  ngOnInit(): void {

    this.facultyForm = this.formBuilder.group({

      code: ['', Validators.required],

      name: ['', Validators.required],

      email: ['', [Validators.required, Validators.email]],

      type: ['', Validators.required],

      status: ['', Validators.required],

      subject: ['', Validators.required]

    });

  }

  onSubmit() {

    if (this.facultyForm.valid) {

      console.log(this.facultyForm.value);

      alert('Faculty Form Submitted Successfully!');

    } else {

      this.facultyForm.markAllAsTouched();

    }

  }

}
