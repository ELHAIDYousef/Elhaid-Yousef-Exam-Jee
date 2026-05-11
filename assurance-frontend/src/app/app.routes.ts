import { Routes } from '@angular/router';
import { ClientList } from './components/clients/client-list/client-list';
import { ClientForm } from './components/clients/client-form/client-form';
import { ContratList } from './components/contrats/contrat-list/contrat-list';

export const routes: Routes = [
  { path: '', redirectTo: 'clients', pathMatch: 'full' },
  { path: 'clients', component: ClientList },
  { path: 'clients/new', component: ClientForm },
  { path: 'contrats', component: ContratList },
];
