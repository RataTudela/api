package com.example.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.api.model.CarritoItem;

public interface CarritoItemRepository extends JpaRepository<CarritoItem, Long> {
}
