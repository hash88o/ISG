
import { Component, EventEmitter, Input, Output, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ProgramChair, Institution, ResearchArea } from '../../../models/program-chair.model';
import { ProgramChairService } from '../../../services/program-chair.service';
import { InstitutionService } from '../../../services/institution.service';
import { ResearchAreaService } from '../../../services/research-area.service';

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

  // Form fields matching backend model
  emailId = '';
  name = '';
  phoneNo = '';
  affiliation = '';
  yearsOfExperience: number | null = null;
  specialization = '';
  bio = '';
  selectedInstitutionId: number | null = null;
  selectedResearchAreaIds: number[] = [];
  
  // Loading state
  loading = false;
  
  // Data for dropdowns
  institutions: Institution[] = [];
  researchAreas: ResearchArea[] = [];

  constructor(
    private chairService: ProgramChairService,
    private institutionService: InstitutionService,
    private researchAreaService: ResearchAreaService
  ) {}

  ngOnInit() {
    this.loadInstitutions();
    this.loadResearchAreas();
    
    if (this.chair) {
      this.emailId = this.chair.emailId;
      this.name = this.chair.name;
      this.phoneNo = this.chair.phoneNo;
      this.affiliation = this.chair.affiliation;
      this.yearsOfExperience = this.chair.yearsOfExperience || null;
      this.specialization = this.chair.specialization || '';
      this.bio = this.chair.bio || '';
      this.selectedInstitutionId = this.chair.institution?.id || null;
      this.selectedResearchAreaIds = this.chair.researchAreas?.map(ra => ra.id) || [];
    }
  }

  loadInstitutions() {
    this.institutionService.getAll().subscribe({
      next: (institutions) => {
        this.institutions = institutions;
      },
      error: (error) => {
        console.error('Error loading institutions:', error);
      }
    });
  }

  loadResearchAreas() {
    this.researchAreaService.getAll().subscribe({
      next: (areas) => {
        this.researchAreas = areas;
      },
      error: (error) => {
        console.error('Error loading research areas:', error);
      }
    });
  }

  save() {
    if (!this.validateForm()) {
      return;
    }

    this.loading = true;
    const chair: ProgramChair = {
      emailId: this.emailId.trim(),
      name: this.name.trim(),
      phoneNo: this.phoneNo.trim(),
      affiliation: this.affiliation.trim(),
      yearsOfExperience: this.yearsOfExperience || undefined,
      specialization: this.specialization.trim() || undefined,
      bio: this.bio.trim() || undefined,
      isActive: true
    };

    // Add ID only for updates
    if (this.chair?.id) {
      chair.id = this.chair.id;
    }

    try {
      const operation = this.chair?.id
        ? this.chairService.update(this.chair.id, chair)
        : this.chairService.create(chair);

      operation.subscribe({
        next: (response) => {
          console.log('Chair saved successfully:', response);
          
          // Handle relationships after main entity is saved
          if (response.id) {
            this.handleRelationships(response.id).then(() => {
              this.loading = false;
              this.close.emit(true);
            }).catch((error) => {
              console.error('Error handling relationships:', error);
              this.loading = false;
              this.close.emit(true); // Still close as main entity was saved
            });
          } else {
            this.loading = false;
            this.close.emit(true);
          }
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

  async handleRelationships(chairId: number): Promise<void> {
    const promises: Promise<any>[] = [];

    // Assign institution if selected
    if (this.selectedInstitutionId) {
      const institutionPromise = new Promise((resolve, reject) => {
        this.chairService.assignToInstitution(chairId, this.selectedInstitutionId!).subscribe({
          next: resolve,
          error: reject
        });
      });
      promises.push(institutionPromise);
    }

    // Assign research areas if selected
    this.selectedResearchAreaIds.forEach(areaId => {
      const areaPromise = new Promise((resolve, reject) => {
        this.chairService.addResearchArea(chairId, areaId).subscribe({
          next: resolve,
          error: reject
        });
      });
      promises.push(areaPromise);
    });

    await Promise.all(promises);
  }

  private validateForm(): boolean {
    const trimmedEmail = this.emailId.trim();
    const trimmedName = this.name.trim();
    const trimmedPhone = this.phoneNo.trim();
    const trimmedAffiliation = this.affiliation.trim();

    if (!trimmedEmail || !trimmedName || !trimmedPhone || !trimmedAffiliation) {
      alert('Please fill in all required fields (Email, Name, Phone, Affiliation)');
      return false;
    }

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(trimmedEmail)) {
      alert('Please enter a valid email address');
      return false;
    }

    if (trimmedPhone.length < 10) {
      alert('Please enter a valid phone number (minimum 10 digits)');
      return false;
    }

    if (this.yearsOfExperience !== null && this.yearsOfExperience < 0) {
      alert('Years of experience cannot be negative');
      return false;
    }

    return true;
  }

  onResearchAreaChange(areaId: number, isChecked: boolean) {
    if (isChecked) {
      if (!this.selectedResearchAreaIds.includes(areaId)) {
        this.selectedResearchAreaIds.push(areaId);
      }
    } else {
      this.selectedResearchAreaIds = this.selectedResearchAreaIds.filter(id => id !== areaId);
    }
  }

  isResearchAreaSelected(areaId: number): boolean {
    return this.selectedResearchAreaIds.includes(areaId);
  }

  cancel() {
    this.close.emit(false);
  }
}
