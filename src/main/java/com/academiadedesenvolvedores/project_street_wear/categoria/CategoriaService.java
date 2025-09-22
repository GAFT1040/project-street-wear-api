package com.academiadedesenvolvedores.project_street_wear.categoria;

import com.academiadedesenvolvedores.project_street_wear.categoria.dto.CategoriaCreateDTO;
import com.academiadedesenvolvedores.project_street_wear.excetions.ConflictException;
import com.academiadedesenvolvedores.project_street_wear.excetions.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {

    @Autowired
    public CategoriaRepository repository;

    public Categoria create(CategoriaCreateDTO dto){
        boolean existe = this.repository.existsByName(dto.getName());
        if(existe) throw new ConflictException("Já existe uma categoria com este nome!");
        Categoria categoria = new Categoria(dto.getName());
        System.out.println(dto.getName());
        return this.repository.save(categoria);
    }

    public Categoria findOne( Integer id){
        Optional<Categoria> categoria = this.repository.findById(id);
        if(categoria.isEmpty()) throw new NotFoundException("Não foi possível achar esta categoria.");
        return categoria.get();
    }

    public List<Categoria> findAll(){
        return this.repository.findAll();
    }

    public String delete(Integer id){
        Categoria categoria = this.findOne(id);
        this.repository.delete(categoria);
        return categoria.getName();
    }

    public Categoria update(CategoriaCreateDTO dto, Integer id){
        Categoria categoria = this.findOne(id);
        if(dto.getName() != null) categoria.setName(dto.getName());
        this.repository.save(categoria);
        return categoria;
    }
}
