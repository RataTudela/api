package com.example.api.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.api.model.Carrito;
import com.example.api.repository.CarritoRepository;

@RestController
@RequestMapping("/api/carritos")
@CrossOrigin(origins = "*")
public class CarritoController {

    private final CarritoRepository carritoRepository;

    public CarritoController(CarritoRepository carritoRepository) {
        this.carritoRepository = carritoRepository;
    }

    @GetMapping
    public List<Carrito> getAllCarritos() {
        return carritoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Carrito getCarritoById(@PathVariable Long id) {
        return carritoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado"));
    }

    @PostMapping
    public Carrito createCarrito(@RequestBody Carrito carrito) {
        carrito.setTotal(0.0);
        return carritoRepository.save(carrito);
    }

    @DeleteMapping("/{id}")
    public void deleteCarrito(@PathVariable Long id) {
        carritoRepository.deleteById(id);
    }
}
