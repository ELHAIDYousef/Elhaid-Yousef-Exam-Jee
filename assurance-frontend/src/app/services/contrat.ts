import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Contrat } from '../models/contrat.model';

@Injectable({
  providedIn: 'root'
})
export class ContratService {

  private api = 'http://localhost:8085/api/contrats';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Contrat[]> {
    return this.http.get<Contrat[]>(this.api);
  }

  getById(id: number): Observable<Contrat> {
    return this.http.get<Contrat>(`${this.api}/${id}`);
  }

  save(contrat: Contrat): Observable<Contrat> {
    return this.http.post<Contrat>(this.api, contrat);
  }

  valider(id: number): Observable<Contrat> {
    return this.http.put<Contrat>(`${this.api}/${id}/valider`, {});
  }

  resilier(id: number): Observable<Contrat> {
    return this.http.put<Contrat>(`${this.api}/${id}/resilier`, {});
  }

  getByClient(clientId: number): Observable<Contrat[]> {
    return this.http.get<Contrat[]>(`http://localhost:8085/api/clients/${clientId}/contrats`);
  }
}
