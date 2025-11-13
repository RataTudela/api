package com.example.api.repository;

import com.example.api.model.Productos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductosRepository extends JpaRepository<Productos,Long>{

    
}
