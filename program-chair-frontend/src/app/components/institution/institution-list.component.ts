import { Component, OnInit } from '@angular/core';
import { InstitutionService } from '../../services/institution.service';
import { Institution } from '../../models/program-chair.model';
import { InstitutionFormComponent } from './institution-form/institution-form.component';
import { CommonModule } from '@angular/common';
@Component({
  selector: 'app-institution-list',
  standalone: true,
  imports: [CommonModule, InstitutionFormComponent],
  templateUrl: './institution-list.component.html',
  styleUrls: ['./institution-list.component.css']
})
export class InstitutionListComponent implements OnInit {
  institutions: Institution[] = [];
  loading = true;
  showForm = false;
  editInstitution: Institution | null = null;

  constructor(private institutionService: InstitutionService) {}

  ngOnInit(): void {
    this.loadInstitutions();
  }

  loadInstitutions() {
    this.loading = true;
    this.institutionService.getAll().subscribe((data: Institution[]) => {
      this.institutions = data;
      this.loading = false;
    });
  }

  onAdd() {
    this.editInstitution = null;
    this.showForm = true;
  }

  onEdit(institution: Institution) {
    this.editInstitution = { ...institution };
    this.showForm = true;
  }

  onDelete(id: number | undefined) {
    if (!id) return;
    if (confirm('Are you sure you want to delete this institution?')) {
      this.institutionService.delete(id).subscribe(() => this.loadInstitutions());
    }
  }

  onSave(institution: Institution) {
    if (this.editInstitution && this.editInstitution.id) {
      this.institutionService.update(this.editInstitution.id, institution).subscribe(() => {
        this.showForm = false;
        this.loadInstitutions();
      });
    } else {
      this.institutionService.create(institution).subscribe(() => {
        this.showForm = false;
        this.loadInstitutions();
      });
    }
  }

  onCancel() {
    this.showForm = false;
    this.editInstitution = null;
  }
}
