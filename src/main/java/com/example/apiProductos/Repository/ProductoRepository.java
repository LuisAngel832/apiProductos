package com.example.apiProductos.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.apiProductos.Model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {     
    Optional<Producto> findBySku(String sku);
    
}
