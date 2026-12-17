import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';

@Component({
  selector: 'app-student-registration',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule
  ],
  templateUrl: './student-registration.component.html',
  styleUrls: ['./student-registration.component.css']
})
export class StudentRegistrationComponent {

  success = false;

  passwordsMatch = true;

  onSubmit(form: NgForm) {

    const password = form.value.password;

    const confirmPassword = form.value.confirmPassword;

    this.passwordsMatch = password === confirmPassword;

    if (this.passwordsMatch) {

      console.log(form.value);

      this.success = true;

      form.reset();

    } else {

      this.success = false;

    }
  }
}
