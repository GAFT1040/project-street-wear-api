package com.academiadedesenvolvedores.project_street_wear.auth;

import com.academiadedesenvolvedores.project_street_wear.auth.dto.LoginDTO;
import com.academiadedesenvolvedores.project_street_wear.auth.dto.LoginResponseDto;
import com.academiadedesenvolvedores.project_street_wear.usuario.Usuario;
import com.academiadedesenvolvedores.project_street_wear.usuario.dto.UsuarioCreateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/create")
    private ResponseEntity<Usuario> create(@Valid @RequestBody UsuarioCreateDTO dto) {
        Usuario usuario = this.service.create(dto);
        return new ResponseEntity<>(usuario, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> logi(@Valid @RequestBody LoginDTO dto) {
        LoginResponseDto responmse = this.service.login(dto);
        return new ResponseEntity<>(responmse, HttpStatus.OK);
    }

}
