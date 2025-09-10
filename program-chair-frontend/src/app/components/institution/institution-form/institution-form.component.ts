import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Institution, InstitutionType } from '../../../models/relationships.model';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-institution-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './institution-form.component.html',
  styleUrls: ['./institution-form.component.css']
})
export class InstitutionFormComponent implements OnInit {
  @Input() institution: Institution | null = null;
  @Output() save = new EventEmitter<Institution>();
  form!: FormGroup;
  institutionTypes = Object.values(InstitutionType);

  constructor(private fb: FormBuilder) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      name: [this.institution?.name || '', Validators.required],
      institutionCode: [this.institution?.institutionCode || ''],
      institutionType: [this.institution?.institutionType || ''],
      address: [this.institution?.address || ''],
      city: [this.institution?.city || ''],
      state: [this.institution?.state || ''],
      country: [this.institution?.country || ''],
      postalCode: [this.institution?.postalCode || ''],
      websiteUrl: [this.institution?.websiteUrl || ''],
      establishedYear: [this.institution?.establishedYear || ''],
      accreditation: [this.institution?.accreditation || '']
    });
  }

  onSubmit() {
    if (this.form.valid) {
      this.save.emit(this.form.value);
    }
  }
}
