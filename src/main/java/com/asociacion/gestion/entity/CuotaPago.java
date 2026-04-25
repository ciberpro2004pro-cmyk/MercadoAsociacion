package com.asociacion.gestion.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "cuotas_pago")
@Data
public class CuotaPago {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCuota;
    @ManyToOne @JoinColumn(name = "id_puesto")
    private Puesto puesto;
    @ManyToOne @JoinColumn(name = "id_servicio")
    private Servicio servicio;

    private Integer mes;
    private Integer anio;
    private Double monto;
    private String estado;
    private LocalDateTime fechaPago;

    @Enumerated(EnumType.STRING)
    private MetodoPago metodoPago; // Nuevo
    private String numeroOperacion; // Nuevo

    public enum MetodoPago { EFECTIVO, TRANSFERENCIA, YAPE_PLIN, TARJETA }
}