import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Conference } from '../../../models/program-chair.model';

@Component({
  selector: 'app-chair-conference-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './chair-conference-form.component.html',
  styleUrls: ['./chair-conference-form.component.css']
})
export class ChairConferenceFormComponent {
  @Input() conference: Conference | null = null;
  @Output() saveConference = new EventEmitter<Conference>();
  @Output() cancelConference = new EventEmitter<void>();

  name = '';
  location = '';
  startDate = '';
  endDate = '';
  description = '';
  website = '';

  ngOnInit() {
    if (this.conference) {
      this.name = this.conference.name;
      this.location = this.conference.location;
      this.startDate = this.conference.startDate || '';
      this.endDate = this.conference.endDate || '';
      this.description = this.conference.description || '';
      this.website = this.conference.website || '';
    }
  }

  save() {
    this.saveConference.emit({
      id: this.conference?.id,
      name: this.name,
      location: this.location,
      startDate: this.startDate,
      endDate: this.endDate,
      description: this.description || undefined,
      website: this.website || undefined
    });
  }

  cancel() {
    this.cancelConference.emit();
  }
}
