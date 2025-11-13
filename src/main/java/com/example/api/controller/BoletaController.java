package com.example.api.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.api.model.Boleta;
import com.example.api.repository.BoletaRepository;

@RestController
@RequestMapping("/api/boletas")
@CrossOrigin(origins = "*")
public class BoletaController {

    private final BoletaRepository boletaRepository;

    public BoletaController(BoletaRepository boletaRepository) {
        this.boletaRepository = boletaRepository;
    }

    @GetMapping
    public List<Boleta> getAll() {
        return boletaRepository.findAll();
    }

    @PostMapping
    public Boleta create(@RequestBody Boleta boleta) {
        return boletaRepository.save(boleta);
    }
}
