package com.academiadedesenvolvedores.project_street_wear.produto;

import com.academiadedesenvolvedores.project_street_wear.produto.dto.ProdutoCreateDTO;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produto")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @GetMapping("/")
    @Operation(summary = "Busca todos os produtos.")
    public ResponseEntity<List<Produto>> findALl(){
        List<Produto> produtos = this.service.findAll();
        return new ResponseEntity<>(produtos, HttpStatus.OK);
    }

    @Operation(summary = "Rota para a criação de um produto." )
    @PostMapping("/")
    public ResponseEntity<Produto> create(@Valid @RequestBody ProdutoCreateDTO dto){
        Produto produto = this.service.create(dto);
        return new ResponseEntity<>(produto, HttpStatus.OK);
    }

//    @Operation(summary = "Rota para deletar um produto." )
//    @DeleteMapping("/{id}")
//    public ResponseEntity<HttpStatus> delete(@PathVariable Integer id){
//        Produto produto = this.service.delete(id);
//        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//    }

    @Operation(summary = "Rota para atualizar um produto." )
    @PutMapping("/{id}")
    public ResponseEntity<Produto> update(@PathVariable Integer id, @Valid @RequestBody ProdutoCreateDTO dto){
        Produto produto = this.service.update(dto, id);
        return new ResponseEntity<>(produto, HttpStatus.OK);
    }

    @Operation(summary = "Rota encontrar produto pelo nome." )
    @GetMapping("/{name}")
    public ResponseEntity<Produto> findByName(@PathVariable String name){
        Produto produto = this.service.findByName(name);
        return new ResponseEntity<>(produto, HttpStatus.OK);
    }
}
