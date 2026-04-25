package com.asociacion.gestion.controller;

import com.asociacion.gestion.entity.Puesto;
import com.asociacion.gestion.repository.PuestoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/puestos")
@CrossOrigin(origins = "http://localhost:4200")
public class PuestoController {

    @Autowired
    private PuestoRepository puestoRepo;

    @GetMapping
    public List<Puesto> listarPuestos() {
        return puestoRepo.findAll();
    }

    @GetMapping("/{id}")
    public Puesto obtenerPorId(@PathVariable Integer id) {
        return puestoRepo.findById(id).orElse(null);
    }

    // Para ver qué puestos pertenecen a un pabellón específico
    @GetMapping("/pabellon/{nombre}")
    public List<Puesto> listarPorPabellon(@PathVariable String nombre) {
        return puestoRepo.findAll().stream()
                .filter(p -> p.getPabellon().equalsIgnoreCase(nombre))
                .toList();
    }
}