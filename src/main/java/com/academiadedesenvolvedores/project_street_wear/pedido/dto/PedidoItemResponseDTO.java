package com.academiadedesenvolvedores.project_street_wear.pedido.dto;

import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.PedidoItems;
import com.mercadopago.client.preference.PreferenceItemRequest;

import java.util.List;

public class PedidoItemResponseDTO {
    List<PedidoItems> itens;
    List<PreferenceItemRequest> itensMercadoPago;

    public PedidoItemResponseDTO(List<PedidoItems> itens, List<PreferenceItemRequest> itensMercadoPago){
        this.setItens(itens);
        this.setItensMercadoPago(itensMercadoPago);
    }

    public List<PedidoItems> getItens() {
        return itens;
    }

    public void setItens(List<PedidoItems> itens) {
        this.itens = itens;
    }

    public List<PreferenceItemRequest> getItensMercadoPago() {
        return itensMercadoPago;
    }

    public void setItensMercadoPago(List<PreferenceItemRequest> itensMercadoPago) {
        this.itensMercadoPago = itensMercadoPago;
    }
}
