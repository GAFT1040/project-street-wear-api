package com.academiadedesenvolvedores.project_street_wear.mercadopago;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mercadopago")
public class MercadoPagoController {

    @Autowired
    private MercadoPagoService service;

    @PostMapping("/")
    @Transactional
    public ResponseEntity<HttpStatus> create(@RequestBody Object body){
        try {
            System.out.println("Gu gay");
            this.service.webhook(body);
        } catch (Exception e){
            System.out.println(e);
        }
        finally {
            return new ResponseEntity<>(HttpStatus.OK);
        }
    }
}
