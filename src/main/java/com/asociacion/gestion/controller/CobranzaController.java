package com.asociacion.gestion.controller;

import com.asociacion.gestion.service.CobranzaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cobranzas")
@CrossOrigin(origins = "http://localhost:4200")
public class CobranzaController {

    @Autowired
    private CobranzaService cobranzaService;

    // Ejemplo: http://localhost:8080/api/cobranzas/generar?mes=4&anio=2026
    @PostMapping("/generar")
    public String generar(@RequestParam Integer mes, @RequestParam Integer anio) {
        cobranzaService.generarCobrosMensuales(mes, anio);
        return "Cobros de " + mes + "/" + anio + " generados exitosamente para todos los puestos.";
    }
}