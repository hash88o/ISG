import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ResearchArea } from '../models/program-chair.model';

@Injectable({ providedIn: 'root' })
export class ResearchAreaService {
  private apiUrl = 'http://localhost:8080/api/research-areas';

  constructor(private http: HttpClient) {}

  getAll(): Observable<ResearchArea[]> {
    return this.http.get<ResearchArea[]>(this.apiUrl);
  }
  getById(id: number): Observable<ResearchArea> {
    return this.http.get<ResearchArea>(`${this.apiUrl}/${id}`);
  }
  create(researchArea: ResearchArea): Observable<ResearchArea> {
    return this.http.post<ResearchArea>(this.apiUrl, researchArea);
  }
  update(id: number, researchArea: ResearchArea): Observable<ResearchArea> {
    return this.http.put<ResearchArea>(`${this.apiUrl}/${id}`, researchArea);
  }
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
