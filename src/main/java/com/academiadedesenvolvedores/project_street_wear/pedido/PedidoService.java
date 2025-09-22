package com.academiadedesenvolvedores.project_street_wear.pedido;

import com.academiadedesenvolvedores.project_street_wear.mercadopago.MercadoPagoService;
import com.academiadedesenvolvedores.project_street_wear.pedido.dto.PedidoCreateDTO;
import com.academiadedesenvolvedores.project_street_wear.pedido.dto.PedidoItemCreateDTO;
import com.academiadedesenvolvedores.project_street_wear.pedido.dto.PedidoItemResponseDTO;
import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.Pedido;
import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.PedidoItems;
import com.academiadedesenvolvedores.project_street_wear.usuario.Usuario;
import com.academiadedesenvolvedores.project_street_wear.util.ValidadorUsuario;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PedidoService {

    @Autowired
    private PedidoRespository respository;

    @Autowired
    private PedidoItemService pedidoItemService;

    @Autowired
    private MercadoPagoService mercadoPagoService;

    @Autowired
    private ValidadorUsuario validadorUsuario;

    @Transactional
    public String criarPedido(PedidoCreateDTO dto) {
        Usuario usuario = this.validadorUsuario.getUsuarioLogado();
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setQuantidade_total(0);
        pedido.setValor_total(new BigDecimal(0));
        Pedido pedidoDB = respository.save(pedido);
        PedidoItemResponseDTO pedidoItems = this.pedidoItemService.create(pedidoDB, dto.getProdutos());
        pedidoDB.setItems(pedidoItems.getItens());
        int quantidadeTotal = pedidoItems.getItens().stream()
                .mapToInt(PedidoItems::getQuantidade) // soma todas as quantidades
                .sum();


        BigDecimal valorTotal = pedidoItems.getItens().stream()
                .map(PedidoItems::getValor_total) // cada item retorna BigDecimal
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        pedidoDB.setQuantidade_total(quantidadeTotal);
        pedidoDB.setValor_total(valorTotal);
        respository.save(pedidoDB);
        return this.mercadoPagoService.create(pedidoDB.getId(), pedidoItems.getItensMercadoPago()).getInitPoint();
    }
}
