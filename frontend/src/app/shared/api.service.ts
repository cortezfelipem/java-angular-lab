import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

const API_BASE_URL = 'http://localhost:8080/api';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private readonly http = inject(HttpClient);

  getAll<T>(resource: string) {
    return this.http.get<T[]>(`${API_BASE_URL}/${resource}`);
  }

  create<TRequest, TResponse>(resource: string, body: TRequest) {
    return this.http.post<TResponse>(`${API_BASE_URL}/${resource}`, body);
  }

  delete(resource: string, id: string) {
    return this.http.delete<void>(`${API_BASE_URL}/${resource}/${id}`);
  }
}
