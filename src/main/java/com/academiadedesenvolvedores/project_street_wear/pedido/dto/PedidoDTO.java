package com.academiadedesenvolvedores.project_street_wear.pedido.dto;

import com.academiadedesenvolvedores.project_street_wear.enums.PedidoStatus;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.commons.lang3.builder.EqualsExclude;

import java.util.List;

public class PedidoDTO extends PedidoResumoDTO{
    @JsonProperty("itens")
    private List<PedidoItemCreateDTO> itens;

    public List<PedidoItemCreateDTO> getItens() {
        return itens;
    }

    public void setItens(List<PedidoItemCreateDTO> itens) {
        this.itens = itens;
    }
}
