import { Component, OnInit } from '@angular/core';
import { RouterModule } from '@angular/router';
import { ProgramChairService } from '../../../services/program-chair.service';
import { ProgramChair } from '../../../models/program-chair.model';
import { CommonModule } from '@angular/common';
import { ChairFormComponent } from '../chair-form/chair-form.component';

@Component({
  selector: 'app-chair-list',
  standalone: true,
  imports: [CommonModule, RouterModule, ChairFormComponent],
  templateUrl: './chair-list.component.html',
  styleUrls: ['./chair-list.component.css']
})
export class ChairListComponent implements OnInit {
  chairs: ProgramChair[] = [];
  loading = true;
  showForm = false;
  editChair: ProgramChair | null = null;
  
  constructor(private chairService: ProgramChairService) {}

  ngOnInit() {
    this.loadChairs();
  }

  loadChairs() {
    this.loading = true;
    this.chairs = [];
    this.chairService.getAll().subscribe({
      next: (data) => {
        console.log('Loaded chairs:', data);
        this.chairs = Array.isArray(data) ? data : [];
        this.loading = false;
      },
      error: (error) => {
        console.error('Error loading chairs:', error);
        this.loading = false;
        if (error.status === 0) {
          alert('Cannot connect to the server. Please check if the backend is running.');
        } else {
          alert('Error loading program chairs. Please try again later.');
        }
      }
    });
  }

  addChair() {
    this.editChair = null;
    this.showForm = true;
  }

  edit(chair: ProgramChair) {
    this.editChair = { ...chair };
    this.showForm = true;
  }

  onFormClose(reload: boolean) {
    this.showForm = false;
    this.editChair = null;
    if (reload) this.loadChairs();
  }

  delete(chair: ProgramChair) {
    if (!chair?.chair_id) {
      console.error('Invalid chair or chair_id');
      return;
    }

    if (confirm(`Are you sure you want to delete program chair "${chair.name}"?`)) {
      this.loading = true;
      this.chairService.delete(chair.chair_id).subscribe({
        next: () => {
          console.log('Successfully deleted chair:', chair.chair_id);
          this.loadChairs();
        },
        error: (error) => {
          console.error('Error deleting chair:', error);
          this.loading = false;
          if (error.status === 404) {
            alert('Program chair not found. It may have been already deleted.');
            this.loadChairs(); // Refresh the list
          } else if (error.status === 409) {
            alert('Cannot delete this program chair as it has related items.');
          } else {
            alert('Error deleting program chair. Please try again.');
          }
        }
      });
    }
  }
}
