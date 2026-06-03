package com.parcial.controllers;

import com.parcial.entities.Empresa;
import com.parcial.services.EmpresaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmpresaController {

    @Autowired
    private EmpresaService empresaService;

    @GetMapping("/empresas")
    public List<Empresa> listar() {
        return empresaService.listar();
    }

    @GetMapping("/empresas/{id}")
    public Empresa consultarPorId(@PathVariable Long id) {
        return empresaService.consultarPorId(id);
    }

    @PostMapping("/empresas/crear")
    public ResponseEntity<Empresa> crear(@RequestBody Empresa empresa) {
        Empresa creada = empresaService.crear(empresa);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/empresas/actualizar/{id}")
    public Empresa actualizar(@PathVariable Long id, @RequestBody Empresa empresa) {
        return empresaService.actualizar(id, empresa);
    }

    @DeleteMapping("/empresas/eliminar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        empresaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
