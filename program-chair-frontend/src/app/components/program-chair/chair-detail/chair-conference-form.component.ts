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
  date = '';

  ngOnInit() {
    if (this.conference) {
      this.name = this.conference.name;
      this.location = this.conference.location;
      this.date = this.conference.date;
    }
  }

  save() {
    this.saveConference.emit({
      id: this.conference?.id ?? 0,
      name: this.name,
      location: this.location,
      date: this.date
    });
  }

  cancel() {
    this.cancelConference.emit();
  }
}
