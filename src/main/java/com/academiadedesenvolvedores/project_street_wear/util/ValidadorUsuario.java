package com.academiadedesenvolvedores.project_street_wear.util;

import com.academiadedesenvolvedores.project_street_wear.excetions.UnauthorizedException;
import com.academiadedesenvolvedores.project_street_wear.usuario.Usuario;
import com.academiadedesenvolvedores.project_street_wear.usuario.UsuarioRepository;
import jakarta.servlet.UnavailableException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class ValidadorUsuario {
    private final UsuarioRepository usuarioRepository;

    public ValidadorUsuario(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario getUsuarioLogado(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth == null || auth.getPrincipal() == null) {
            throw new UnauthorizedException("Usuário não encontrado");
        }

        System.out.println(auth.getPrincipal());
        System.out.println("erro");

        Integer usuarioId = (Integer) auth.getPrincipal();
        return usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new UnauthorizedException("Usuário não encontrado"));
    }
}
