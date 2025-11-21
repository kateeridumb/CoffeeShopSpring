package com.example.spring_mvc_crud.services;

import com.example.spring_mvc_crud.models.Category;
import com.example.spring_mvc_crud.repositories.CategoryRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repo;

    @Override
    public List<Category> getAll() { return repo.findAll(); }

    @Override
    public Category getById(Long id) { return repo.findById(id); }

    @Override
    public void save(Category category) { repo.save(category); }

    @Override
    public void deleteLogical(List<Long> ids) {
        ids.forEach(id -> {
            Category c = repo.findById(id);
            if (c != null) { c.setDeleted(true); repo.save(c); }
        });
    }

    @Override
    public void deletePhysical(List<Long> ids) {
        ids.forEach(repo::deleteById);
    }
}
