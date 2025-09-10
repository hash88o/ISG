import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Committee } from '../../../models/program-chair.model';

@Component({
  selector: 'app-chair-committee-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './chair-committee-form.component.html',
  styleUrls: ['./chair-committee-form.component.css']
})
export class ChairCommitteeFormComponent {
  @Input() committee: Committee | null = null;
  @Output() saveCommittee = new EventEmitter<Committee>();
  @Output() cancelCommittee = new EventEmitter<void>();

  name = '';
  description = '';

  ngOnInit() {
    if (this.committee) {
      this.name = this.committee.name;
      this.description = this.committee.description;
    }
  }

  save() {
    this.saveCommittee.emit({
      id: this.committee?.id ?? 0,
      name: this.name,
      description: this.description
    });
  }

  cancel() {
    this.cancelCommittee.emit();
  }
}
