
import { Component, EventEmitter, Input, Output, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ProgramChair } from '../../../models/program-chair.model';
import { ProgramChairService } from '../../../services/program-chair.service';

@Component({
  selector: 'app-chair-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './chair-form.component.html',
  styleUrls: ['./chair-form.component.css']
})
export class ChairFormComponent implements OnInit {
  @Input() chair: ProgramChair | null = null;
  @Output() close = new EventEmitter<boolean>();

  chair_id: number | null = null;
  email_id = '';
  name = '';
  phone_no = '';
  affiliation = '';
  loading = false;

  constructor(private chairService: ProgramChairService) {}

  ngOnInit() {
    if (this.chair) {
      this.chair_id = this.chair.chair_id;
      this.email_id = this.chair.email_id;
      this.name = this.chair.name;
      this.phone_no = this.chair.phone_no;
      this.affiliation = this.chair.affiliation;
    }
  }

  save() {
    if (!this.validateForm()) {
      return;
    }

    this.loading = true;
    const chair: ProgramChair = {
      chair_id: this.chair?.chair_id || 0,
      email_id: this.email_id.trim(),
      name: this.name.trim(),
      phone_no: this.phone_no.trim(),
      affiliation: this.affiliation.trim()
    };

    try {
      const operation = this.chair?.chair_id
        ? this.chairService.update(this.chair.chair_id, chair)
        : this.chairService.create(chair);

      operation.subscribe({
        next: (response) => {
          console.log('Chair saved successfully:', response);
          this.loading = false;
          this.close.emit(true);
        },
        error: (error) => {
          console.error('Error saving chair:', error);
          this.loading = false;
          if (error.status === 400) {
            alert('Invalid input. Please check your data and try again.');
          } else if (error.status === 409) {
            alert('A program chair with this email already exists.');
          } else {
            alert('Error saving program chair. Server error occurred.');
          }
        }
      });
    } catch (error) {
      console.error('Exception while saving chair:', error);
      this.loading = false;
      alert('Error processing your request. Please check your input.');
    }
  }

  private validateForm(): boolean {
    const trimmedEmail = this.email_id.trim();
    const trimmedName = this.name.trim();
    const trimmedPhone = this.phone_no.trim();
    const trimmedAffiliation = this.affiliation.trim();

    if (!trimmedEmail || !trimmedName || !trimmedPhone || !trimmedAffiliation) {
      alert('Please fill in all required fields');
      return false;
    }

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(trimmedEmail)) {
      alert('Please enter a valid email address');
      return false;
    }

    if (trimmedPhone.length < 10) {
      alert('Please enter a valid phone number');
      return false;
    }

    return true;
  }

  cancel() {
    this.close.emit(false);
  }
}
