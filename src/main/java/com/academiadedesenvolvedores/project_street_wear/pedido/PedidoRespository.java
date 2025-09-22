package com.academiadedesenvolvedores.project_street_wear.pedido;

import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.Pedido;
import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.PedidoItems;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PedidoRespository extends JpaRepository<Pedido, Integer> {
}
