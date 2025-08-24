import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  generateUI(prompt: string): Observable<any> {
    return this.http.post(`${this.baseUrl}/generate-ui`, { userProblem: prompt });
  }

 enhancePrompt(prompt: string): Observable<{ enhancedPrompt: string }> {
  return this.http.post<{ enhancedPrompt: string }>(
    `${this.baseUrl}/enhance-prompt`,
    { prompt }
  );
}
}
