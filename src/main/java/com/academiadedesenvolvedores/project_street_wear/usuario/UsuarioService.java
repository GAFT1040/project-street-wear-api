package com.academiadedesenvolvedores.project_street_wear.usuario;

import com.academiadedesenvolvedores.project_street_wear.enums.Role;
import com.academiadedesenvolvedores.project_street_wear.excetions.ConflictException;
import com.academiadedesenvolvedores.project_street_wear.usuario.dto.UsuarioCreateDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioRepository repository;


    public Usuario findByEmail(String email) {
        Optional<Usuario> usuario = this.repository.findByEmail(email);
        if (usuario.isEmpty()) throw new RuntimeException("Usuário não encontrado!");
        return usuario.get();
    }

    public Usuario findById(int id){
        Optional<Usuario> usuario = this.repository.findById(id);
        if(usuario.isEmpty()) throw new RuntimeException("Usuario não econtrado!");
        return usuario.get();
    }


    public Usuario create(UsuarioCreateDTO dto) {
        boolean existe = this.repository.existsByEmail(dto.getEmail());
        if (existe) throw new ConflictException("Já existe um usuário com esse email.");
        String hash = passwordEncoder.encode(dto.getPassword());
        Usuario usuario = new Usuario(dto.getName(), dto.getEmail(), hash, dto.getRole());
        Usuario salvo = this.repository.save(usuario);
        salvo.setPassword(null);
        return salvo;
    }

    public Usuario delete(Integer id){
        Usuario usuario = this.findById(id);
        this.repository.delete(usuario);
        return null;
    }

    public Usuario update(UsuarioCreateDTO dto, String email){
        Usuario usuario = this.findByEmail(email);
        if(dto.getEmail() != null && usuario.getEmail() != dto.getEmail()) {
            usuario.setEmail(dto.getEmail());
        }
        if (dto.getName() != null) {
            usuario.setName(dto.getName());
        }
        this.repository.save(usuario);
        return usuario;
    }

    public Boolean comparePassword(String password, Usuario usuario) {
        return this.passwordEncoder.matches(password, usuario.getPassword());
    }
}
