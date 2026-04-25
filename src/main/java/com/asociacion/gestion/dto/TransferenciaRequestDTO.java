package com.asociacion.gestion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TransferenciaRequestDTO {
    @NotNull(message = "El ID del puesto es obligatorio")
    private Integer idPuesto;

    @NotNull(message = "El ID del socio entrante es obligatorio")
    private Integer idSocioEntrante;

    @NotBlank(message = "La observación es necesaria para el trámite")
    private String observacion;

    @NotNull(message = "ID del trabajador que atiende es obligatorio")
    private Integer idUsuarioTramite;

    private Double costoTransferencia; // Nuevo
}