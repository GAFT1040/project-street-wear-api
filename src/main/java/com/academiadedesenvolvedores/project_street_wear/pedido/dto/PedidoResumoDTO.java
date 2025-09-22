package com.academiadedesenvolvedores.project_street_wear.pedido.dto;

import com.academiadedesenvolvedores.project_street_wear.enums.PedidoStatus;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PedidoResumoDTO {
    @JsonProperty("valor_total")
    private Double valorTotal;

    @JsonProperty("quantidade_total")
    private Integer quantidadeTotal;

    private PedidoStatus status;

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Integer getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public void setQuantidadeTotal(Integer quantidadeTotal) {
        this.quantidadeTotal = quantidadeTotal;
    }

    public PedidoStatus getStatus() {
        return status;
    }

    public void setStatus(PedidoStatus status) {
        this.status = status;
    }
}
