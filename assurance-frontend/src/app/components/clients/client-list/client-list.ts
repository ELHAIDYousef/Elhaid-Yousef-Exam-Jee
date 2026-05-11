import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Client } from '../../../models/client.model';
import { ClientService } from '../../../services/client';
import { NgForOf } from '@angular/common';

@Component({
  selector: 'app-client-list',
  imports: [NgForOf],
  templateUrl: './client-list.html',
  styleUrl: './client-list.css'
})
export class ClientList implements OnInit {

  clients: Client[] = [];

  constructor(private clientService: ClientService, private router: Router) {}

  ngOnInit() {
    this.clientService.getAll().subscribe((data: Client[]) => this.clients = data);
  }

  delete(id: number) {
    this.clientService.delete(id).subscribe(() => {
      this.clients = this.clients.filter(c => c.id !== id);
    });
  }

  goToForm() {
    this.router.navigate(['/clients/new']);
  }

  voirContrats(id: number) {
    this.router.navigate(['/contrats'], { queryParams: { clientId: id } });
  }
}
