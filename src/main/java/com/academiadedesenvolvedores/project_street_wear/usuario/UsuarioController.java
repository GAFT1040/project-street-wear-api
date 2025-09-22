package com.academiadedesenvolvedores.project_street_wear.usuario;

import com.academiadedesenvolvedores.project_street_wear.categoria.Categoria;
import com.academiadedesenvolvedores.project_street_wear.usuario.dto.UsuarioCreateDTO;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping("/")
    @Operation(summary = "Rota para a criação de um usuário." )
    public ResponseEntity<Usuario> create(@Valid @RequestBody UsuarioCreateDTO dto){
        Usuario usuario = this.service.create(dto);
        return new ResponseEntity<>(usuario, HttpStatus.CREATED);
    }

    @GetMapping("/{email}")
    @Operation(summary = "Busca um usuário por email.")
    public ResponseEntity<Usuario> findByEmail(@PathVariable String email){
        Usuario usuario = this.service.findByEmail(email);
        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um usuário por id.")
    public ResponseEntity<Usuario> findById(@PathVariable Integer id){
        Usuario usuario = this.service.findById(id);
        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }

    @PreAuthorize("hasRole('USER'))")
    @DeleteMapping("/{id} ")
    @Operation(summary = "Deleta um usuário por por id.")
    public ResponseEntity<Usuario> deletar(@PathVariable Integer id) {
        Usuario usuario = this.service.delete(id);
        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }

    @PutMapping("/")
    @Operation(summary = "Atualiza um usuário por email")
    public ResponseEntity<Usuario> update(@Valid @RequestBody UsuarioCreateDTO dto, @PathVariable String email){
        Usuario usuario = this.service.update(dto, email);
        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }


}
