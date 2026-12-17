
import { Component, Inject, OnInit } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { Store } from '@ngrx/store';

import { MaterialModule } from '../../Material.Module';
import { Associates } from '../../Store/Model/Associate.model';
import {
  addassociate,
  updateassociate
} from '../../Store/Associate/Associate.Action';
import { getassociate } from '../../Store/Associate/Associate.Selector';

@Component({
  selector: 'app-addassociate',
  standalone: true,
  imports: [MaterialModule],
  templateUrl: './addassociate.component.html',
  styleUrl: './addassociate.component.css'
})
export class AddassociateComponent implements OnInit {

  title = 'Create Associate';
  isedit = false;

  associateform = this.builder.group({
    id: this.builder.control(0),
    name: this.builder.control('', Validators.required),
    email: this.builder.control(
      '',
      [Validators.required, Validators.email]
    ),
    phone: this.builder.control('', Validators.required),
    address: this.builder.control('', Validators.required),
    type: this.builder.control('CUSTOMER'),
    group: this.builder.control('level1'),
    status: this.builder.control(true)
  });

  constructor(
    private builder: FormBuilder,
    private ref: MatDialogRef<AddassociateComponent>,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private store: Store
  ) {}

  ngOnInit(): void {
    this.title = this.data.title || 'Create Associate';
    this.isedit = this.data.isedit || false;

    if (this.isedit && this.data.id !== undefined) {
      this.store.select(getassociate).subscribe(res => {
        if (res) {
          this.associateform.patchValue({
            id: res.id,
            name: res.name,
            email: res.email,
            phone: res.phone,
            address: res.address,
            group: res.associategroup,
            type: res.type,
            status: res.status
          });
        }
      });
    }
  }

  ClosePopup(): void {
    this.ref.close();
  }

  SaveAssociate(): void {

    if (this.associateform.invalid) {
      this.associateform.markAllAsTouched();
      return;
    }

    const formValue = this.associateform.getRawValue();

    const obj: Associates = {
      id: formValue.id ?? 0,
      name: formValue.name ?? '',
      email: formValue.email ?? '',
      phone: formValue.phone ?? '',
      address: formValue.address ?? '',
      associategroup: formValue.group ?? 'level1',
      type: formValue.type ?? 'CUSTOMER',
      status: formValue.status ?? true
    };

    if (obj.id === 0) {
      this.store.dispatch(addassociate({ inputdata: obj }));
    } else {
      this.store.dispatch(updateassociate({ inputdata: obj }));
    }

    this.ClosePopup();
  }
}
