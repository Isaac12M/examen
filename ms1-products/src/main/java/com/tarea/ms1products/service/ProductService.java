package com.tarea.ms1products.service;

import com.tarea.ms1products.dto.ProductDTO;
import com.tarea.ms1products.model.Product;
import com.tarea.ms1products.repository.ProductRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Page<Product> getAll(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }

    public Optional<Product> getById(Long id) {
        return repo.findById(id);
    }

    public Page<Product> search(String name, String email, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        if (name != null && !name.isBlank() && email != null && !email.isBlank()) {
            return repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(name, email, pageable);
        }
        if (name != null && !name.isBlank()) {
            return repo.findByNameContainingIgnoreCase(name, pageable);
        }
        if (email != null && !email.isBlank()) {
            return repo.findByEmailContainingIgnoreCase(email, pageable);
        }
        return getAll(page, size);
    }

    public Product create(ProductDTO dto) {
        Product p = new Product(null, dto.getName(), dto.getEmail(), dto.getDescription(), dto.getPrice(), dto.getStock());
        return repo.save(p);
    }

    public Optional<Product> update(Long id, ProductDTO dto) {
        return repo.findById(id).map(p -> {
            p.setName(dto.getName());
            p.setEmail(dto.getEmail());
            p.setDescription(dto.getDescription());
            p.setPrice(dto.getPrice());
            p.setStock(dto.getStock());
            return repo.save(p);
        });
    }

    public Optional<Product> partialUpdate(Long id, Map<String, Object> fields) {
        return repo.findById(id).map(p -> {
            if (fields.containsKey("name"))        p.setName((String) fields.get("name"));
            if (fields.containsKey("email"))       p.setEmail((String) fields.get("email"));
            if (fields.containsKey("description")) p.setDescription((String) fields.get("description"));
            if (fields.containsKey("price"))       p.setPrice(Double.valueOf(fields.get("price").toString()));
            if (fields.containsKey("stock"))       p.setStock(Integer.valueOf(fields.get("stock").toString()));
            return repo.save(p);
        });
    }

    public boolean delete(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}