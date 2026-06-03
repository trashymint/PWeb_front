package com.parcial.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parcial.entities.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    
}
