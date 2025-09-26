package com.academiadedesenvolvedores.project_street_wear.pedido;

import com.academiadedesenvolvedores.project_street_wear.pedido.dto.PedidoItemCreateDTO;
import com.academiadedesenvolvedores.project_street_wear.pedido.dto.PedidoItemResponseDTO;
import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.Pedido;
import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.PedidoItems;
import com.academiadedesenvolvedores.project_street_wear.produto.Produto;
import com.academiadedesenvolvedores.project_street_wear.produto.ProdutoService;
import com.mercadopago.client.preference.PreferenceItemRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class PedidoItemService {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private PedidoRespository repository;

    public PedidoItemResponseDTO create(Pedido pedido, List<PedidoItemCreateDTO> dtoList) {
        Set<Integer> seen = new HashSet<>();
        List<Integer> duplicados = new ArrayList<>();

        for (PedidoItemCreateDTO dto : dtoList) {
            if (!seen.add(dto.getProduto())) {
                duplicados.add(dto.getProduto());
            }
        }

        if (!duplicados.isEmpty()) {
            throw new IllegalArgumentException("Existem produtos duplicados no pedido.");
        }

        List<PedidoItems> itens = new ArrayList<>();
        List<PreferenceItemRequest> itemsMercadoPago = new ArrayList<>();

        for (PedidoItemCreateDTO dto : dtoList) {
            Produto produto = produtoService.findById(dto.getProduto());

            BigDecimal subTotal = dto.getValor_unitario().multiply(BigDecimal.valueOf(dto.getQuantidade()));

            BigDecimal valorTotal = subTotal
                    .add(dto.getAcrescimo() != null ? dto.getAcrescimo() : BigDecimal.ZERO)
                    .subtract(dto.getDesconto() != null ? dto.getDesconto() : BigDecimal.ZERO);

            PedidoItems item = new PedidoItems();
            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(dto.getQuantidade());
            item.setValor_unitario(dto.getValor_unitario());
            item.setSubtotal(subTotal);
            item.setDesconto(dto.getDesconto());
            item.setAcrescimo(dto.getAcrescimo());
            item.setValor_total(valorTotal);

            itens.add(item);

            PreferenceItemRequest itemRequest =
                    PreferenceItemRequest.builder()
                            .id(produto.getId().toString())
                            .title(produto.getName())
                            .pictureUrl(produto.getFoto())
                            .categoryId(produto.getCategoria().getId().toString())
                            .quantity(dto.getQuantidade())
                            .currencyId("BRL")
                            .unitPrice(dto.getValor_unitario())
                            .build();
            itemsMercadoPago.add(itemRequest);
        }
        return new PedidoItemResponseDTO(itens, itemsMercadoPago);
    }

}
