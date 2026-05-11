import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { Client } from '../../../models/client.model';
import { ClientService } from '../../../services/client';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-client-form',
  imports: [FormsModule],
  templateUrl: './client-form.html',
  styleUrl: './client-form.css'
})
export class ClientForm {

  client: Client = { nom: '', email: '' };

  constructor(private clientService: ClientService, private router: Router) {}

  save() {
    this.clientService.save(this.client).subscribe(() => {
      this.router.navigate(['/clients']);
    });
  }

  cancel() {
    this.router.navigate(['/clients']);
  }
}
