import { Component, OnInit } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { Contrat } from '../../../models/contrat.model';
import { ContratService } from '../../../services/contrat';
import { NgForOf } from '@angular/common';

@Component({
  selector: 'app-contrat-list',
  imports: [NgForOf],
  templateUrl: './contrat-list.html',
  styleUrl: './contrat-list.css'
})
export class ContratList implements OnInit {

  contrats: Contrat[] = [];

  constructor(
    private contratService: ContratService,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit() {
    const clientId = this.route.snapshot.queryParams['clientId'];
    if (clientId) {
      this.contratService.getByClient(clientId).subscribe((data: Contrat[]) => this.contrats = data);
    } else {
      this.contratService.getAll().subscribe((data: Contrat[]) => this.contrats = data);
    }
  }

  valider(id: number) {
    this.contratService.valider(id).subscribe((data: Contrat) => {
      const index = this.contrats.findIndex(c => c.id === id);
      this.contrats[index] = data;
    });
  }

  resilier(id: number) {
    this.contratService.resilier(id).subscribe((data: Contrat) => {
      const index = this.contrats.findIndex(c => c.id === id);
      this.contrats[index] = data;
    });
  }

  goToForm() {
    this.router.navigate(['/contrats/new']);
  }
}
