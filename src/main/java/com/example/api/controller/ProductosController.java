package com.example.api.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.api.model.Productos;
import com.example.api.repository.ProductosRepository;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*") 
public class ProductosController {

    private final ProductosRepository productoRepository;

    public ProductosController(ProductosRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @GetMapping
    public List<Productos> getAllProductos() {
        return productoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Productos getProductoById(@PathVariable Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @PostMapping
    public Productos createProducto(@RequestBody Productos producto) {
        return productoRepository.save(producto);
    }

    @PutMapping("/{id}")
    public Productos updateProducto(@PathVariable Long id, @RequestBody Productos detallesProducto) {
        Productos producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        producto.setTitle(detallesProducto.getTitle());
        producto.setDescription(detallesProducto.getDescription());
        producto.setPrice(detallesProducto.getPrice());
        producto.setImage(detallesProducto.getImage());
        producto.setQty(detallesProducto.getQty());
        producto.setCategory(detallesProducto.getCategory()); 

        return productoRepository.save(producto);
    }

    @DeleteMapping("/{id}")
    public void deleteProducto(@PathVariable Long id) {
        productoRepository.deleteById(id);
    }
}

