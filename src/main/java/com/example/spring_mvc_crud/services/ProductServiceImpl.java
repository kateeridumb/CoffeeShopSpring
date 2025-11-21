package com.example.spring_mvc_crud.services;

import com.example.spring_mvc_crud.models.Product;
import com.example.spring_mvc_crud.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    @Override
    public List<Product> getAll() { return repo.findAll(); }

    @Override
    public Product getById(Long id) { return repo.findById(id); }

    @Override
    public void save(Product product) { repo.save(product); }

   @Override
    public void deleteLogical(List<Long> ids) {
        ids.forEach(repo::deleteLogicalById);
    }

    public void deleteLogicalOne(Long id) {
        repo.deleteLogicalById(id);
    }

    public void deletePhysicalOne(Long id) {
        repo.deleteById(id);
    }

    @Override
    public void deletePhysical(List<Long> ids) {
        ids.forEach(repo::deleteById);
    }

    @Override
    public List<Product> searchAndSort(String title, String sort) {
        return repo.searchAndSort(title, sort);
    }
}

