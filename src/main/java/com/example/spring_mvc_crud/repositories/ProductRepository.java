package com.example.spring_mvc_crud.repositories;

import com.example.spring_mvc_crud.models.Product;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ProductRepository {

    private final List<Product> products = new ArrayList<>();
    private long idCounter = 1;

    public List<Product> findAll() { return products; }

    public Product findById(Long id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    public void save(Product p) {
        if (p.getId() == null) p.setId(idCounter++);
        products.removeIf(x -> x.getId().equals(p.getId()));
        products.add(p);
    }

    public void deleteById(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }

    public List<Product> searchAndSort(String title, String sort) {
        return products.stream()
                .filter(p -> p.getTitle().toLowerCase().contains(title.toLowerCase()))
                .sorted((a,b) -> {
                    if ("asc".equals(sort)) return a.getPrice().compareTo(b.getPrice());
                    if ("desc".equals(sort)) return b.getPrice().compareTo(a.getPrice());
                    return 0;
                }).toList();
    }

    public List<Product> findAllActive() {
    return products.stream()
            .filter(p -> !p.getDeleted())
            .toList();
    }

    public void deleteLogicalById(Long id) {
    Product p = findById(id);
    if (p != null) {
        p.setDeleted(true);
        save(p);
    }
    }
}
