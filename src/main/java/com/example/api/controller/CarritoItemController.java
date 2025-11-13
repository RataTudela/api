package com.example.api.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.api.model.CarritoItem;
import com.example.api.repository.CarritoItemRepository;

@RestController
@RequestMapping("/api/carrito-items")
@CrossOrigin(origins = "*")
public class CarritoItemController {

    private final CarritoItemRepository carritoItemRepository;

    public CarritoItemController(CarritoItemRepository carritoItemRepository) {
        this.carritoItemRepository = carritoItemRepository;
    }

    @GetMapping
    public List<CarritoItem> getAllItems() {
        return carritoItemRepository.findAll();
    }

    @PostMapping
    public CarritoItem addItem(@RequestBody CarritoItem item) {
        return carritoItemRepository.save(item);
    }

    @PutMapping("/{id}")
    public CarritoItem updateItem(@PathVariable Long id, @RequestBody CarritoItem detalles) {
        CarritoItem item = carritoItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item no encontrado"));
        item.setCantidad(detalles.getCantidad());
        item.setSubtotal(detalles.getSubtotal());
        return carritoItemRepository.save(item);
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Long id) {
        carritoItemRepository.deleteById(id);
    }
}
