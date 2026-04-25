package com.asociacion.gestion.service;

import com.asociacion.gestion.dto.TransferenciaRequestDTO;

public interface TransferenciaService {
    String realizarTraspaso(TransferenciaRequestDTO dto);
}