package com.academiadedesenvolvedores.project_street_wear.categoria.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public class CategoriaCreateDTO{
    @NotBlank(message = "A 'categoria_nome' é de preenchimento obrigatório.")
    @Schema(description = "Nome da categoria", example = "Calças")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
