import { Routes } from '@angular/router';
import { ClientList } from './components/clients/client-list/client-list';
import { ClientForm } from './components/clients/client-form/client-form';

export const routes: Routes = [
  { path: '', redirectTo: 'clients', pathMatch: 'full' },
  { path: 'clients', component: ClientList },
  { path: 'clients/new', component: ClientForm },
];
