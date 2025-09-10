import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Conference, ConferenceStatus } from '../../../models/program-chair.model';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-conference-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './conference-form.component.html',
  styleUrls: ['./conference-form.component.css']
})
export class ConferenceFormComponent implements OnInit {
  @Input() conference: Conference | null = null;
  @Output() save = new EventEmitter<Conference>();
  form!: FormGroup;
  statusOptions = Object.values(ConferenceStatus);

  constructor(private fb: FormBuilder) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      name: [this.conference?.name || '', Validators.required],
      conferenceCode: [this.conference?.conferenceCode || ''],
      startDate: [this.conference?.startDate || ''],
      endDate: [this.conference?.endDate || ''],
      location: [this.conference?.location || ''],
      description: [this.conference?.description || ''],
      maxParticipants: [this.conference?.maxParticipants || ''],
      registrationFee: [this.conference?.registrationFee || ''],
      status: [this.conference?.status || 'PLANNED'],
      programChairId: [this.conference?.programChairId || '']
    });
  }

  onSubmit() {
    if (this.form.valid) {
      this.save.emit(this.form.value);
    }
  }
}
