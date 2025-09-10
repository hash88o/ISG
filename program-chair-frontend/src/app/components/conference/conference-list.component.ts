import { Component, OnInit } from '@angular/core';
import { ConferenceService } from '../../services/conference.service';
import { Conference } from '../../models/program-chair.model';
import { ConferenceFormComponent } from './conference-form/conference-form.component';
import { CommonModule } from '@angular/common';
@Component({
  selector: 'app-conference-list',
  standalone: true,
  imports: [CommonModule, ConferenceFormComponent],
  templateUrl: './conference-list.component.html',
  styleUrls: ['./conference-list.component.css']
})
export class ConferenceListComponent implements OnInit {
  conferences: Conference[] = [];
  loading = true;
  showForm = false;
  editConference: Conference | null = null;

  constructor(private conferenceService: ConferenceService) {}

  ngOnInit(): void {
    this.loadConferences();
  }

  loadConferences() {
    this.loading = true;
    this.conferenceService.getAll().subscribe((data: Conference[]) => {
      this.conferences = data;
      this.loading = false;
    });
  }

  onAdd() {
    this.editConference = null;
    this.showForm = true;
  }

  onEdit(conference: Conference) {
    this.editConference = { ...conference };
    this.showForm = true;
  }

  onDelete(id: number | undefined) {
    if (!id) return;
    if (confirm('Are you sure you want to delete this conference?')) {
      this.conferenceService.delete(id).subscribe(() => this.loadConferences());
    }
  }

  onSave(conference: Conference) {
    if (this.editConference && this.editConference.id) {
      this.conferenceService.update(this.editConference.id, conference).subscribe(() => {
        this.showForm = false;
        this.loadConferences();
      });
    } else {
      this.conferenceService.create(conference).subscribe(() => {
        this.showForm = false;
        this.loadConferences();
      });
    }
  }

  onCancel() {
    this.showForm = false;
    this.editConference = null;
  }
}
