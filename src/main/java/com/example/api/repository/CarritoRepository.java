package com.example.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.api.model.Carrito;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {
}

