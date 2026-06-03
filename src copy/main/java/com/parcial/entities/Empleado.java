package com.parcial.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;

@Entity
@Table(name = "empleado")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    public Long id;

    @Column(name = "nombre", nullable = false)
    public String nombre;

    @Column(name = "cargo", nullable = false)
    public String cargo;

    @Column(name = "correo", nullable = false)
    public String correo;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id", nullable = false, foreignKey = @ForeignKey(name = "fk_empleado_empresa"))
    public Empresa empresa;
}
