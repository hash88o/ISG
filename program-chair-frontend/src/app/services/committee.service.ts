import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Committee } from '../models/relationships.model';

@Injectable({ providedIn: 'root' })
export class CommitteeService {
  private apiUrl = 'http://localhost:8080/api/committees';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Committee[]> {
    return this.http.get<Committee[]>(this.apiUrl);
  }
  getById(id: number): Observable<Committee> {
    return this.http.get<Committee>(`${this.apiUrl}/${id}`);
  }
  create(committee: Committee): Observable<Committee> {
    return this.http.post<Committee>(this.apiUrl, committee);
  }
  update(id: number, committee: Committee): Observable<Committee> {
    return this.http.put<Committee>(`${this.apiUrl}/${id}`, committee);
  }
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
