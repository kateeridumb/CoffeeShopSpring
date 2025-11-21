package com.example.spring_mvc_crud.services;

import com.example.spring_mvc_crud.models.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAll();
    Product getById(Long id);
    void save(Product product);
    void deleteLogical(List<Long> ids);
    void deletePhysical(List<Long> ids);
    List<Product> searchAndSort(String title, String sort);

    void deleteLogicalOne(Long id);
    void deletePhysicalOne(Long id);
}
