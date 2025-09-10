import { Component, OnInit } from '@angular/core';
import { CommitteeService } from '../../services/committee.service';
import { Committee } from '../../models/relationships.model';
import { CommitteeFormComponent } from './committee-form/committee-form.component';
import { CommonModule } from '@angular/common';
@Component({
  selector: 'app-committee-list',
  standalone: true,
  imports: [CommonModule, CommitteeFormComponent],
  templateUrl: './committee-list.component.html',
  styleUrls: ['./committee-list.component.css']
})
export class CommitteeListComponent implements OnInit {
  committees: Committee[] = [];
  loading = true;
  showForm = false;
  editCommittee: Committee | null = null;

  constructor(private committeeService: CommitteeService) {}

  ngOnInit(): void {
    this.loadCommittees();
  }

  loadCommittees() {
    this.loading = true;
    this.committeeService.getAll().subscribe((data: Committee[]) => {
      this.committees = data;
      this.loading = false;
    });
  }

  onAdd() {
    this.editCommittee = null;
    this.showForm = true;
  }

  onEdit(committee: Committee) {
    this.editCommittee = { ...committee };
    this.showForm = true;
  }

  onDelete(id: number | undefined) {
    if (!id) return;
    if (confirm('Are you sure you want to delete this committee?')) {
      this.committeeService.delete(id).subscribe(() => this.loadCommittees());
    }
  }

  onSave(committee: Committee) {
    if (this.editCommittee && this.editCommittee.id) {
      this.committeeService.update(this.editCommittee.id, committee).subscribe(() => {
        this.showForm = false;
        this.loadCommittees();
      });
    } else {
      this.committeeService.create(committee).subscribe(() => {
        this.showForm = false;
        this.loadCommittees();
      });
    }
  }

  onCancel() {
    this.showForm = false;
    this.editCommittee = null;
  }
}
