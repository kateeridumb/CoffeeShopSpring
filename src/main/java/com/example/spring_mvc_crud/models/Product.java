package com.example.spring_mvc_crud.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    private Long id;

    @NotBlank(message = "Название обязательно")
    private String title;

    @Positive(message = "Цена должна быть > 0")
    private Double price;

    private Category category;
    private Boolean deleted = false;
}
