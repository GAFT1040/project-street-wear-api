package com.academiadedesenvolvedores.project_street_wear.pedido.dto;

import com.academiadedesenvolvedores.project_street_wear.produto.Produto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

@Schema(description = "LIsta dos produtos dentro dos pedido.")
@Valid
public class PedidoCreateDTO{
    @NotEmpty(message = "O pedido deve possuir pelo menos um produto.")
    private List<PedidoItemCreateDTO> produtos;

    public List<PedidoItemCreateDTO> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<PedidoItemCreateDTO> produtos) {
        this.produtos = produtos;
    }
}
