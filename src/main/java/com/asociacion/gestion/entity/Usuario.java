package com.asociacion.gestion.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUsuario;

    @Column(unique = true, nullable = false, length = 50)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, length = 100)
    private String nombreCompleto;

    @Column(unique = true, length = 8)
    private String dni; // Identificación oficial del trabajador

    @Column(unique = true)
    private String correo; // Para comunicación formal

    private String telefono;

    @Enumerated(EnumType.STRING)
    private RolUsuario rol;

    private Boolean activo = true; // Para "deshabilitar" cuentas sin borrar historial

    public enum RolUsuario {
        ADMIN, TESORERO, RECEPCIONISTA
    }
}