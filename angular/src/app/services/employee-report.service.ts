import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class EmployeeReportService {
  private readonly http = inject(HttpClient);

  generate(): Observable<never> {
    return this.http.post<never>('/api/employees/report', {});
  }
}
