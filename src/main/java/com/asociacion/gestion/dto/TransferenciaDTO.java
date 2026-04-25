package com.asociacion.gestion.dto;

import lombok.Data;

@Data
public class TransferenciaDTO {
    private Integer idPuesto;
    private Integer idSocioEntrante;
    private Integer idUsuarioTramite;
    private String observacion;
}