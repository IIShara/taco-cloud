package com.example.taco_cloud.model;

import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Table 
public class Taco {

    @Id 
    private Long id;
    
    private Date createdAt = new Date();

    @NotNull 
    @Size(min=5, message = "Наименование должно содержать не менее 5 символов")
    private String name;

    @NotNull 
    @Size(min=1, message = "Необходимо выбрать хотя бы 1 ингридиент")
    private List<IngredientRef> ingredients;
}
