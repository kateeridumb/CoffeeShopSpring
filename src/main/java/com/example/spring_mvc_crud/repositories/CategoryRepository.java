package com.example.spring_mvc_crud.repositories;

import com.example.spring_mvc_crud.models.Category;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CategoryRepository {

    private final List<Category> categories = new ArrayList<>();
    private long idCounter = 1;

    public List<Category> findAll() {
        return categories;
    }

    public Category findById(Long id) {
        return categories.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public void save(Category c) {
        if (c.getId() == null) c.setId(idCounter++);
        categories.removeIf(x -> x.getId().equals(c.getId()));
        categories.add(c);
    }

    public void deleteById(Long id) {
        categories.removeIf(c -> c.getId().equals(id));
    }
}
