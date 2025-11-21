package com.example.spring_mvc_crud.models;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {
    private Long id;

    @NotBlank(message = "Название категории обязательно")
    private String name;

    private Boolean deleted = false;
}
