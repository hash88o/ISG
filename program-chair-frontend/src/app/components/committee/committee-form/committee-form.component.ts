import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Committee, CommitteeType } from '../../../models/program-chair.model';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-committee-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './committee-form.component.html',
  styleUrls: ['./committee-form.component.css']
})
export class CommitteeFormComponent implements OnInit {
  @Input() committee: Committee | null = null;
  @Output() save = new EventEmitter<Committee>();
  form!: FormGroup;
  committeeTypes = Object.values(CommitteeType);

  constructor(private fb: FormBuilder) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      name: [this.committee?.name || '', Validators.required],
      committeeCode: [this.committee?.committeeCode || ''],
      description: [this.committee?.description || ''],
      formationDate: [this.committee?.formationDate || ''],
      dissolutionDate: [this.committee?.dissolutionDate || ''],
      committeeType: [this.committee?.committeeType || ''],
      isActive: [this.committee?.isActive ?? true],
      meetingFrequency: [this.committee?.meetingFrequency || '']
    });
  }

  onSubmit() {
    if (this.form.valid) {
      this.save.emit(this.form.value);
    }
  }
}
