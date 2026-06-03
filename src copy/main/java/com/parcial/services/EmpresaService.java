package com.parcial.services;

import com.parcial.entities.Empresa;
import com.parcial.repositories.EmpresaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.parcial.entities.Empresa;
import com.parcial.entities.Empleado;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmpresaService {

    @Autowired
    private EmpresaRepository empresaRepository;

    public List<Empresa> listar() {
        return empresaRepository.findAll();
    }

    public Empresa consultarPorId(Long id) {
        return empresaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada con ID: " + id));
    }

    @Transactional
    public Empresa crear(Empresa empresa) {
        empresa.id = null;
        empresa.empleados = null;
        return empresaRepository.save(empresa);
    }

    @Transactional
    public Empresa actualizar(Long id, Empresa datos) {
        Empresa empresa = consultarPorId(id);

        if (datos.nombre != null) {
            empresa.nombre = datos.nombre;
        }
        if (datos.nit != null) {
            empresa.nit = datos.nit;
        }
        if (datos.ciudad != null) {
            empresa.ciudad = datos.ciudad;
        }
        if (datos.sector != null) {
            empresa.sector = datos.sector;
        }

        return empresaRepository.save(empresa);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!empresaRepository.existsById(id)) {
            throw new RuntimeException("Empresa no encontrada con ID: " + id);
        }
        empresaRepository.deleteById(id);
    }
}
