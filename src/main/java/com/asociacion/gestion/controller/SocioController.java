package com.asociacion.gestion.controller;

import com.asociacion.gestion.entity.Socio;
import com.asociacion.gestion.repository.SocioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/socios")
@CrossOrigin(origins = "http://localhost:4200") // <--- ¡Añade esto!
public class SocioController {

    @Autowired
    private SocioRepository socioRepo;

    @GetMapping
    public List<Socio> listarTodos() {
        return socioRepo.findAll();
    }

    @PostMapping
    public Socio guardar(@RequestBody Socio socio) {
        return socioRepo.save(socio);
    }

    @GetMapping("/{dni}")
    public Socio buscarPorDni(@PathVariable String dni) {
        // Asumiendo que añades el método en el repository, si no, usa findAll y filtra
        return socioRepo.findAll().stream()
                .filter(s -> s.getDni().equals(dni))
                .findFirst()
                .orElse(null);
    }
}