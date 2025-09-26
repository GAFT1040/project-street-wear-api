package com.academiadedesenvolvedores.project_street_wear.auth;

import com.academiadedesenvolvedores.project_street_wear.auth.dto.LoginDTO;
import com.academiadedesenvolvedores.project_street_wear.auth.dto.LoginResponseDto;
import com.academiadedesenvolvedores.project_street_wear.enums.Role;
import com.academiadedesenvolvedores.project_street_wear.excetions.NotFoundException;
import com.academiadedesenvolvedores.project_street_wear.excetions.UnauthorizedException;
import com.academiadedesenvolvedores.project_street_wear.usuario.Usuario;
import com.academiadedesenvolvedores.project_street_wear.usuario.UsuarioService;
import com.academiadedesenvolvedores.project_street_wear.usuario.dto.UsuarioCreateDTO;
import com.academiadedesenvolvedores.project_street_wear.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UsuarioService service;

    @Autowired
    private JwtUtil jwtUtil;

    public Usuario create(UsuarioCreateDTO dto) {
        dto.setRole(Role.USER);
        return this.service.create(dto);
    }

    public LoginResponseDto login(LoginDTO dto) throws UnauthorizedException {
        Usuario usuario = this.service.findByEmail(dto.getEmail());
        Boolean match = this.service.comparePassword(dto.getPassword(), usuario);
        if (!match) throw new UnauthorizedException("Informações incorretas!");
        String token = jwtUtil.gerar(usuario.getId(), usuario.getRole());
        LoginResponseDto responseDto = new LoginResponseDto();
        responseDto.setAccessToken(token);
        responseDto.setUser(usuario);
        return responseDto;
    }
}
