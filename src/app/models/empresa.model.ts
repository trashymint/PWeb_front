export interface Empresa {
  id: number;
  nombre: string;
  nit: string;
  ciudad: string;
  sector: string;
}

export interface EmpresaCreate {
  nombre: string;
  nit: string;
  ciudad: string;
  sector: string;
}
