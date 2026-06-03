import { Injectable } from '@angular/core';
import axios, { AxiosInstance } from 'axios';
import { Empresa, EmpresaCreate } from '../models/empresa.model';

const API_URL = '/api/v1';

@Injectable({
  providedIn: 'root',
})
export class EmpresaService {
  private readonly axios: AxiosInstance;

  constructor() {
    this.axios = axios.create({
      baseURL: API_URL,
      headers: {
        'Content-Type': 'application/json',
        Accept: 'application/json',
      },
    });
  }

  listar(): Promise<Empresa[]> {
    return this.axios
      .get<Empresa[]>('/empresas')
      .then((response) => response.data)
      .catch((error) => {
        console.error('Error al listar empresas:', error);
        throw error;
      });
  }

  crear(empresa: EmpresaCreate): Promise<Empresa> {
    return this.axios
      .post<Empresa>('/empresas/crear', empresa)
      .then((response) => response.data)
      .catch((error) => {
        console.error('Error al crear empresa:', error);
        throw error;
      });
  }
}
