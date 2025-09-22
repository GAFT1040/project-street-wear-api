package com.academiadedesenvolvedores.project_street_wear.pedido.dto;

import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.Pedido;
import com.academiadedesenvolvedores.project_street_wear.produto.Produto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class PedidoItemCreateDTO {
    @Schema(description = "ID do produto.")
    @NotNull(message = "O id do produto não pode ser null")
    private Integer produto;

    @Schema(description = "Quantidade do produto.")
    @NotNull(message = "Quantidade não pode ser null.")
    @Min(value = 1, message = "A quantidade mínima é 1.")
    private Integer quantidade;

    @Schema(description = "Valor unitário do produto.")
    @NotNull(message = "Valor-Unitário nao pode ser null.")
    @Min(value = 1, message = "A quantidade mínima é 1.")
    private BigDecimal valor_unitario;

    @Schema(description = "Desconto aplicado.")
    @NotNull(message = "Valor do desconto não pode ser aplicado.")
    @DecimalMin(value = "0.00", message = "O desconto não pode ser negativo.")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal desconto;

    @Schema(description = "Acrescimo aplicado.")
    @NotNull(message = "Valor do acrescimo não pode ser null")
    @DecimalMin(value = "0.00", message = "Valor do acrescimo não pode ser um número nagetivo.")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal acrescimo;

    public Integer getProduto() {
        return produto;
    }

    public void setProduto(Integer produto) {
        this.produto = produto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getValor_unitario() {
        return valor_unitario;
    }

    public void setValor_unitario(BigDecimal valor_unitario) {
        this.valor_unitario = valor_unitario;
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public void setDesconto(BigDecimal desconto) {
        this.desconto = desconto;
    }

    public BigDecimal getAcrescimo() {
        return acrescimo;
    }

    public void setAcrescimo(BigDecimal acrescimo) {
        this.acrescimo = acrescimo;
    }
}