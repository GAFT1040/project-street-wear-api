package com.academiadedesenvolvedores.project_street_wear.pedido;

import com.academiadedesenvolvedores.project_street_wear.pedido.dto.PedidoCreateDTO;
import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.Pedido;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedido")
public class PedidoController {

    @Autowired
    private PedidoService service;

    @PostMapping("/")
    @Operation(summary = "Cria pedido.")
    public ResponseEntity<String> criarPedido(@Valid @RequestBody PedidoCreateDTO dto) {
        String pedido = this.service.criarPedido(dto);
        return new ResponseEntity<>(pedido, HttpStatus.CREATED);
    }
}
