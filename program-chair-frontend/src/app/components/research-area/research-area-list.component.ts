import { Component, OnInit } from '@angular/core';
import { ResearchAreaService } from '../../services/research-area.service';
import { ResearchArea } from '../../models/relationships.model';
import { ResearchAreaFormComponent } from './research-area-form/research-area-form.component';
import { CommonModule } from '@angular/common';
@Component({
  selector: 'app-research-area-list',
  standalone: true,
  imports: [CommonModule, ResearchAreaFormComponent],
  templateUrl: './research-area-list.component.html',
  styleUrls: ['./research-area-list.component.css']
})
export class ResearchAreaListComponent implements OnInit {
  researchAreas: ResearchArea[] = [];
  loading = true;
  showForm = false;
  editResearchArea: ResearchArea | null = null;

  constructor(private researchAreaService: ResearchAreaService) {}

  ngOnInit(): void {
    this.loadResearchAreas();
  }

  loadResearchAreas() {
    this.loading = true;
    this.researchAreaService.getAll().subscribe((data: ResearchArea[]) => {
      this.researchAreas = data;
      this.loading = false;
    });
  }

  onAdd() {
    this.editResearchArea = null;
    this.showForm = true;
  }

  onEdit(researchArea: ResearchArea) {
    this.editResearchArea = { ...researchArea };
    this.showForm = true;
  }

  onDelete(id: number | undefined) {
    if (!id) return;
    if (confirm('Are you sure you want to delete this research area?')) {
      this.researchAreaService.delete(id).subscribe(() => this.loadResearchAreas());
    }
  }

  onSave(researchArea: ResearchArea) {
    if (this.editResearchArea && this.editResearchArea.id) {
      this.researchAreaService.update(this.editResearchArea.id, researchArea).subscribe(() => {
        this.showForm = false;
        this.loadResearchAreas();
      });
    } else {
      this.researchAreaService.create(researchArea).subscribe(() => {
        this.showForm = false;
        this.loadResearchAreas();
      });
    }
  }

  onCancel() {
    this.showForm = false;
    this.editResearchArea = null;
  }
}
