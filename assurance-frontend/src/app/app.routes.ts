import { Routes } from '@angular/router';
import { ClientList } from './components/clients/client-list/client-list';

export const routes: Routes = [
  { path: '', redirectTo: 'clients', pathMatch: 'full' },
  { path: 'clients', component: ClientList },
];
