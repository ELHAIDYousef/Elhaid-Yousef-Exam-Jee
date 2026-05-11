import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { Contrat } from '../../../models/contrat.model';
import { ContratService } from '../../../services/contrat';
import { FormsModule } from '@angular/forms';
import { NgIf } from '@angular/common';

@Component({
  selector: 'app-contrat-form',
  imports: [FormsModule, NgIf],
  templateUrl: './contrat-form.html',
  styleUrl: './contrat-form.css'
})
export class ContratForm {

  contrat: Contrat = {
    type: 'AUTO',
    montantCotisation: 0,
    dureeContrat: 12,
    tauxCouverture: 0,
    clientId: 0
  };

  constructor(private contratService: ContratService, private router: Router) {}

  save() {
    this.contratService.save(this.contrat).subscribe(() => {
      this.router.navigate(['/contrats']);
    });
  }

  cancel() {
    this.router.navigate(['/contrats']);
  }
}
