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

  bio = '';
  expertise = '';

  ngOnInit() {
    if (this.profile) {
      this.bio = this.profile.bio;
      this.expertise = this.profile.expertise;
    }
  }

  save() {
    this.saveProfile.emit({
      id: this.profile?.id ?? 0,
      bio: this.bio,
      expertise: this.expertise
    });
  }

  cancel() {
    this.cancelProfile.emit();
  }
}
