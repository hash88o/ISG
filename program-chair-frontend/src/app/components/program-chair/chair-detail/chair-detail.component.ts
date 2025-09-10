


import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProgramChair, ChairProfile, Conference, Committee } from '../../../models/program-chair.model';
import { ActivatedRoute } from '@angular/router';
import { ProgramChairService } from '../../../services/program-chair.service';
import { ChairProfileFormComponent } from './chair-profile-form.component';
import { ChairConferenceFormComponent } from './chair-conference-form.component';
import { ChairCommitteeFormComponent } from './chair-committee-form.component';

@Component({
  selector: 'app-chair-detail',
  standalone: true,
  imports: [CommonModule, ChairProfileFormComponent, ChairConferenceFormComponent, ChairCommitteeFormComponent],
  templateUrl: './chair-detail.component.html',
  styleUrls: ['./chair-detail.component.css']
})
export class ChairDetailComponent implements OnInit {
  deleteConference(conf: Conference) {
    if (this.chair && conf.id && confirm('Delete this conference from Program Chair?')) {
      this.loading = true;
      this.chairService.deleteConference(this.chair.chair_id, conf.id).subscribe({
        next: () => {
          this.reloadChair();
        },
        error: (error) => {
          console.error('Error deleting conference:', error);
          this.loading = false;
          alert('Error deleting conference. Please try again.');
        }
      });
    }
  }

  deleteCommittee(comm: Committee) {
    if (this.chair && comm.id && confirm('Delete this committee from Program Chair?')) {
      this.loading = true;
      this.chairService.deleteCommittee(this.chair.chair_id, comm.id).subscribe({
        next: () => {
          this.reloadChair();
        },
        error: (error) => {
          console.error('Error deleting committee:', error);
          this.loading = false;
          alert('Error deleting committee. Please try again.');
        }
      });
    }
  }
  chair: ProgramChair | null = null;
  loading = true;

  showProfileForm = false;
  showConferenceForm = false;
  showCommitteeForm = false;
  editConference: Conference | null = null;
  editCommittee: Committee | null = null;

  constructor(
    private route: ActivatedRoute,
    private chairService: ProgramChairService
  ) {}

  ngOnInit() {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    if (id) {
      this.loading = true;
      this.chairService.getById(id).subscribe({
        next: (data) => {
          this.chair = data;
          this.loading = false;
        },
        error: (error) => {
          console.error('Error loading chair details:', error);
          this.loading = false;
          alert('Error loading program chair details. Please try again.');
        }
      });
    }
  }

  openProfileForm() {
    this.showProfileForm = true;
  }
  onSaveProfile(profile: ChairProfile) {
    if (this.chair) {
      this.chairService.updateProfile(this.chair.chair_id, profile).subscribe(() => {
        this.reloadChair();
        this.showProfileForm = false;
      });
    }
  }
  closeProfileForm() {
    this.showProfileForm = false;
  }

  openConferenceForm(conf: Conference | null = null) {
    this.editConference = conf;
    this.showConferenceForm = true;
  }
  onSaveConference(conference: Conference) {
    if (this.chair) {
      const obs = conference.id
        ? this.chairService.updateConference(this.chair.chair_id, conference)
        : this.chairService.addConference(this.chair.chair_id, conference);
      obs.subscribe(() => {
        this.reloadChair();
        this.showConferenceForm = false;
        this.editConference = null;
      });
    }
  }
  closeConferenceForm() {
    this.showConferenceForm = false;
    this.editConference = null;
  }

  openCommitteeForm(comm: Committee | null = null) {
    this.editCommittee = comm;
    this.showCommitteeForm = true;
  }
  onSaveCommittee(committee: Committee) {
    if (this.chair) {
      const obs = committee.id
        ? this.chairService.updateCommittee(this.chair.chair_id, committee)
        : this.chairService.addCommittee(this.chair.chair_id, committee);
      obs.subscribe(() => {
        this.reloadChair();
        this.showCommitteeForm = false;
        this.editCommittee = null;
      });
    }
  }
  closeCommitteeForm() {
    this.showCommitteeForm = false;
    this.editCommittee = null;
  }

  private reloadChair() {
    if (this.chair) {
      this.loading = true;
      this.chairService.getById(this.chair.chair_id).subscribe({
        next: (data) => {
          this.chair = data;
          this.loading = false;
        },
        error: (error) => {
          console.error('Error reloading chair:', error);
          this.loading = false;
        }
      });
    }
  }
}
