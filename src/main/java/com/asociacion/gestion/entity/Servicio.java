package com.asociacion.gestion.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "servicios")
@Data
public class Servicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idServicio;

    private String nombreServicio;

    @Enumerated(EnumType.STRING) // Importante para que en la BD se guarde como texto
    private TipoCobro tipoCobro;

    private Double costoTotalExterno;
    private Double montoFijoPuesto;
}