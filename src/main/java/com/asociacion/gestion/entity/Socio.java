package com.asociacion.gestion.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "socios")
@Data
public class Socio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_socio")
    private Integer idSocio;
    private String dni;
    private String ruc; // Nuevo
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo; // Nuevo
    private String direccion; // Nuevo
    @Column(name = "estado_solvencia") // <-- VITAL: Coincidir con el SQL
    private Boolean estadoSolvencia = true;
}