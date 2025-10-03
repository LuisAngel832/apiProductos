package com.example.apiProductos.Service;


import com.example.apiProductos.Model.Producto;
import com.example.apiProductos.Repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductoRepository repository;

    public ProductService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listAll() {
        return repository.findAll();
    }

    public Optional<Producto> getById(Long id) {
        return repository.findById(id);
    }

    public Producto save(Producto product) {
        return repository.save(product);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

