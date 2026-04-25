package com.asociacion.gestion.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "puestos")
@Data
public class Puesto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPuesto;
    private String numeroPuesto;
    private String pabellon;
    private String medidas; // Nuevo (ej: 3x3m)

    @Enumerated(EnumType.STRING)
    private EstadoPuesto estadoPuesto; // Nuevo

    @ManyToOne @JoinColumn(name = "id_socio_actual")
    private Socio socioActual;

    public enum EstadoPuesto { OCUPADO, VACANTE, MANTENIMIENTO }
}