import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ChairProfile } from '../../../models/program-chair.model';

@Component({
  selector: 'app-chair-profile-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './chair-profile-form.component.html',
  styleUrls: ['./chair-profile-form.component.css']
})
export class ChairProfileFormComponent {
  @Input() profile: ChairProfile | null = null;
  @Output() saveProfile = new EventEmitter<ChairProfile>();
  @Output() cancelProfile = new EventEmitter<void>();

  nationality = '';
  publicationsCount: number | null = null;
  awardsReceived = '';
  socialLinkedin = '';
  socialTwitter = '';

  ngOnInit() {
    if (this.profile) {
      this.nationality = this.profile.nationality || '';
      this.publicationsCount = this.profile.publicationsCount || null;
      this.awardsReceived = this.profile.awardsReceived || '';
      this.socialLinkedin = this.profile.socialLinkedin || '';
      this.socialTwitter = this.profile.socialTwitter || '';
    }
  }

  save() {
    this.saveProfile.emit({
      id: this.profile?.id,
      nationality: this.nationality || undefined,
      publicationsCount: this.publicationsCount || undefined,
      awardsReceived: this.awardsReceived || undefined,
      socialLinkedin: this.socialLinkedin || undefined,
      socialTwitter: this.socialTwitter || undefined
    });
  }

  cancel() {
    this.cancelProfile.emit();
  }
}
