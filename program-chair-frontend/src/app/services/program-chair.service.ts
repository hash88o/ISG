// ...existing code...
import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpHeaders } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, tap } from 'rxjs/operators';
import { ProgramChair, ChairProfile, Conference, Committee } from '../models/program-chair.model';

@Injectable({ providedIn: 'root' })
export class ProgramChairService {
  private apiUrl = 'http://localhost:8080/api/program-chairs';
  private httpOptions = {
    headers: new HttpHeaders({
      'Content-Type': 'application/json',
      'Accept': 'application/json'
    })
  };

  constructor(private http: HttpClient) {}

  private handleError(error: HttpErrorResponse): Observable<never> {
    let errorMessage = 'An error occurred';
    if (error.error instanceof ErrorEvent) {
      // Client-side error
      errorMessage = error.error.message;
    } else {
      // Server-side error
      errorMessage = `Error Code: ${error.status}\nMessage: ${error.message}`;
    }
    console.error(errorMessage);
    return throwError(() => error);
  }

  getAll(): Observable<ProgramChair[]> {
    return this.http.get<ProgramChair[]>(this.apiUrl, this.httpOptions)
      .pipe(
        tap(chairs => console.log('Fetched chairs:', chairs)),
        catchError(this.handleError)
      );
  }

  getById(id: number): Observable<ProgramChair> {
    return this.http.get<ProgramChair>(`${this.apiUrl}/${id}`, this.httpOptions)
      .pipe(
        tap(chair => console.log('Fetched chair:', chair)),
        catchError(this.handleError)
      );
  }

  create(chair: ProgramChair): Observable<ProgramChair> {
    console.log('Sending chair data:', JSON.stringify(chair, null, 2));
    console.log('HTTP Options:', this.httpOptions);
    // Use the new /create endpoint that works with DTO
    return this.http.post<ProgramChair>(`${this.apiUrl}/create`, chair, this.httpOptions)
      .pipe(
        tap(newChair => console.log('Created chair:', newChair)),
        catchError(this.handleError)
      );
  }

  update(id: number, chair: ProgramChair): Observable<ProgramChair> {
    return this.http.put<ProgramChair>(`${this.apiUrl}/${id}`, chair, this.httpOptions)
      .pipe(
        tap(updatedChair => console.log('Updated chair:', updatedChair)),
        catchError(this.handleError)
      );
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`, this.httpOptions)
      .pipe(
        tap(() => console.log('Deleted chair ID:', id)),
        catchError(this.handleError)
      );
  }
  // Profile (One-to-One)
  updateProfile(chairId: number, profile: ChairProfile): Observable<ChairProfile> {
    return this.http.put<ChairProfile>(`${this.apiUrl}/${chairId}/profile`, profile);
  }

  // Conferences (One-to-Many)
  addConference(chairId: number, conference: Conference): Observable<Conference> {
    return this.http.post<Conference>(`${this.apiUrl}/${chairId}/conferences`, conference);
  }
  updateConference(chairId: number, conference: Conference): Observable<Conference> {
    return this.http.put<Conference>(`${this.apiUrl}/${chairId}/conferences/${conference.id}`, conference);
  }

  deleteConference(chairId: number, conferenceId: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${chairId}/conferences/${conferenceId}`);
  }

  // Committees (Many-to-Many)
  addCommittee(chairId: number, committee: Committee): Observable<Committee> {
    return this.http.post<Committee>(`${this.apiUrl}/${chairId}/committees`, committee);
  }
  updateCommittee(chairId: number, committee: Committee): Observable<Committee> {
    return this.http.put<Committee>(`${this.apiUrl}/${chairId}/committees/${committee.id}`, committee);
  }
  deleteCommittee(chairId: number, committeeId: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${chairId}/committees/${committeeId}`);
  }

  // Institution (Many-to-One)
  assignToInstitution(chairId: number, institutionId: number): Observable<ProgramChair> {
    return this.http.put<ProgramChair>(`${this.apiUrl}/${chairId}/institution/${institutionId}`, {})
      .pipe(catchError(this.handleError));
  }

  // Research Areas (Many-to-Many)
  addResearchArea(chairId: number, researchAreaId: number): Observable<ProgramChair> {
    return this.http.post<ProgramChair>(`${this.apiUrl}/${chairId}/research-areas/${researchAreaId}`, {})
      .pipe(catchError(this.handleError));
  }
}
