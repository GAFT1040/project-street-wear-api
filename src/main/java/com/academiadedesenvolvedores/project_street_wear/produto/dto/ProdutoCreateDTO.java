package com.academiadedesenvolvedores.project_street_wear.produto.dto;


import com.academiadedesenvolvedores.project_street_wear.categoria.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.orm.jpa.persistenceunit.SmartPersistenceUnitInfo;

import java.math.BigDecimal;

public class ProdutoCreateDTO {

    @NotBlank(message = "O 'nome' é de preenchimento obrigatório. ")
    @Size(min = 2, max = 120, message = "O nome deve ter entre 2 e 120 caractéres.")
    @Schema(description = "Nome do produto", example = "Calça")
    private String name;

    @NotBlank(message = "A 'foto' é de preenchimento obrigatório. ")
    @Schema(description = "URL da imagem que setá utilizada.", example = "https/http")
    private String foto;

    @NotNull(message = "A 'categoria' é de preenchimento obrigatório.")
    @Schema(description = "Caategoria_id do produto", example = "1")
    private Integer categoria;

    @NotNull(message = "O 'valor' é de preenchimento obrigatório.")
    @Schema(description = "Valor do produto.", example = "2.000")
    private BigDecimal value;

    @Size(min = 2, max = 150, message = "O nome deve ter entre 2 e 150 caractéres.")
    @Schema(description = "Marca do produto", example = "SufGang")
    @NotBlank(message = "A 'mark' é de preenchimento obrigatório.")
    private String mark;

    @Schema(description = "Cor do produto", example = "Roxo")
    @NotBlank(message = "Cor do produto.")
    private String color;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public Integer getCategoria() {
        return categoria;
    }

    public void setCategoria(Integer categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValor(BigDecimal valor) {
        this.value = valor;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
