package com.asociacion.gestion.controller;

import com.asociacion.gestion.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository; // Inyectamos el repositorio


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        // Buscamos al usuario real en MySQL
        return usuarioRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password)) // Validamos la clave
                .map(user -> ResponseEntity.ok(Collections.singletonMap("rol", user.getRol())))
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());

    }
}