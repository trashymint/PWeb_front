import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { Empresa, EmpresaCreate } from '../../models/empresa.model';
import { EmpresaService } from '../../services/empresa.service';

@Component({
  selector: 'app-empresas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './empresas.component.html',
  styleUrl: './empresas.component.css',
})
export class EmpresasComponent implements OnInit {
  empresas: Empresa[] = [];

  empresa: EmpresaCreate = {
    nombre: '',
    nit: '',
    ciudad: '',
    sector: '',
  };

  constructor(private empresaService: EmpresaService) {}

  ngOnInit(): void {
    this.cargarEmpresas();
  }

  cargarEmpresas(): void {
    this.empresaService
      .listar()
      .then((empresas) => {
        this.empresas = empresas;
      })
      .catch((error) => {
        console.error('Error al listar empresas:', error);
      });
  }

  onSubmit(form: NgForm): void {
    if (!form.valid) {
      return;
    }

    this.empresaService
      .crear({ ...this.empresa })
      .then(() => {
        form.resetForm();
        this.empresa = { nombre: '', nit: '', ciudad: '', sector: '' };
        this.cargarEmpresas();
      })
      .catch((error) => {
        console.error('Error al crear empresa:', error);
      });
  }
}
