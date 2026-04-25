package com.asociacion.gestion.controller;

import com.asociacion.gestion.dto.TransferenciaRequestDTO;
import com.asociacion.gestion.service.TransferenciaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transferencias")
@CrossOrigin(origins = "http://localhost:4200")
public class TransferenciaController {

    @Autowired
    private TransferenciaService service;

    @PostMapping("/procesar")
    public ResponseEntity<String> procesar(@Valid @RequestBody TransferenciaRequestDTO dto) {
        String resultado = service.realizarTraspaso(dto);
        if (resultado.contains("ERROR")) {
            return ResponseEntity.badRequest().body(resultado);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }
}