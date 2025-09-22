package com.academiadedesenvolvedores.project_street_wear.categoria;

import com.academiadedesenvolvedores.project_street_wear.categoria.dto.CategoriaCreateDTO;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categoria")
public class CategoriaController {


    @Autowired
    private CategoriaService service;

    @PostMapping("/")
    @Operation(summary = "Rota para a criação de uma categoria.")
    public ResponseEntity<Categoria> create(@Valid @RequestBody CategoriaCreateDTO dto){
        Categoria categoria = this.service.create(dto);
        return new ResponseEntity<>(categoria, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Localiza categoria por id.")
    public  ResponseEntity<Categoria> findOne(@PathVariable Integer id){
        Categoria categoria = this.service.findOne(id);
        return new ResponseEntity<>(categoria, HttpStatus.OK);
    }

    @GetMapping("/")
    @Operation(summary = "Localiza toadas as categorias.")
    public ResponseEntity<List<Categoria>> findAll(){
        List<Categoria> categoria = this.service.findAll();
        return new ResponseEntity<>(categoria, HttpStatus.OK);
    }

//    @DeleteMapping("/{id}")
//    @Operation(summary = "Deleta categoria por id.")
//    public ResponseEntity<String> delete(@PathVariable Integer id){
//        String categoria = this.service.delete(id);
//        return new ResponseEntity<>(categoria, HttpStatus.OK);
//    }

    @PatchMapping("/id")
    @Operation(summary = "Atualiza categoria por id.")
    public ResponseEntity<Categoria> update(@PathVariable Integer id, @Valid @RequestBody CategoriaCreateDTO dto){
        Categoria categoria = this.service.update(dto, id);
        return new ResponseEntity<>(categoria, HttpStatus.OK);
    }
}
