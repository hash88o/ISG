import { Component, OnInit, Input, Output, EventEmitter } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ResearchArea } from '../../../models/program-chair.model';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-research-area-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './research-area-form.component.html',
  styleUrls: ['./research-area-form.component.css']
})
export class ResearchAreaFormComponent implements OnInit {
  @Input() researchArea: ResearchArea | null = null;
  @Output() save = new EventEmitter<ResearchArea>();
  form!: FormGroup;

  constructor(private fb: FormBuilder) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      name: [this.researchArea?.name || '', Validators.required],
      areaCode: [this.researchArea?.areaCode || ''],
      description: [this.researchArea?.description || ''],
      parentArea: [this.researchArea?.parentArea || ''],
      keywords: [this.researchArea?.keywords || ''],
      isActive: [this.researchArea?.isActive ?? true]
    });
  }

  onSubmit() {
    if (this.form.valid) {
      this.save.emit(this.form.value);
    }
  }
}
