package com.parcial.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.parcial.entities.Empresa;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
    
}
