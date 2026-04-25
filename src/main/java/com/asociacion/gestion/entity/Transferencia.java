package com.asociacion.gestion.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "transferencias")
@Data
public class Transferencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idTransferencia;

    @ManyToOne
    @JoinColumn(name = "id_puesto")
    private Puesto puesto;

    @ManyToOne
    @JoinColumn(name = "id_socio_saliente")
    private Socio socioSaliente;

    @ManyToOne
    @JoinColumn(name = "id_socio_entrante")
    private Socio socioEntrante;

    private String observacion;
    private LocalDateTime fechaTramite = LocalDateTime.now();

    private Double costoTransferencia; // Nuevo

}