package com.example.spring_mvc_crud.services;

import com.example.spring_mvc_crud.models.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getAll();
    Category getById(Long id);
    void save(Category category);
    void deleteLogical(List<Long> ids);
    void deletePhysical(List<Long> ids);
}
