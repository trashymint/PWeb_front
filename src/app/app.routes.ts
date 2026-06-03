import { Routes } from '@angular/router';
import { EmpresasComponent } from './pages/empresas/empresas.component';

export const routes: Routes = [
  { path: '', component: EmpresasComponent },
  { path: '**', redirectTo: '' },
];
