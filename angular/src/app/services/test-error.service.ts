import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class TestErrorService {
  private readonly http = inject(HttpClient);

  trigger(): Observable<never> {
    return this.http.post<never>('/api/test/trigger-error', {});
  }
}
