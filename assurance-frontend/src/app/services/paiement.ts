import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Paiement } from '../models/paiement.model';

@Injectable({
  providedIn: 'root'
})
export class PaiementService {

  private api = 'http://localhost:8085/api/paiements';

  constructor(private http: HttpClient) {}

  save(paiement: Paiement): Observable<Paiement> {
    return this.http.post<Paiement>(this.api, paiement);
  }

  getByContrat(contratId: number): Observable<Paiement[]> {
    return this.http.get<Paiement[]>(`${this.api}/contrat/${contratId}`);
  }
}
