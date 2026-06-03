package com.parcial.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "empresa")
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "nombre", nullable = false) 
    public String nombre;

    @Column(name = "nit", nullable = false)
    public String nit;

    @Column(name = "ciudad", nullable = false)
    public String ciudad;

    @Column(name = "sector", nullable = false   )
    public String sector;

    @JsonIgnore
    @OneToMany(mappedBy = "empresa", cascade = CascadeType.ALL)
    public List<Empleado> empleados;
}
