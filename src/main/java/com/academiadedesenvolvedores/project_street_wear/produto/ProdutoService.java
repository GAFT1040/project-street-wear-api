package com.academiadedesenvolvedores.project_street_wear.produto;

import com.academiadedesenvolvedores.project_street_wear.categoria.Categoria;
import com.academiadedesenvolvedores.project_street_wear.categoria.CategoriaService;
import com.academiadedesenvolvedores.project_street_wear.pedido.entitys.Pedido;
import com.academiadedesenvolvedores.project_street_wear.produto.dto.ProdutoCreateDTO;
import com.academiadedesenvolvedores.project_street_wear.excetions.ConflictException;
import com.academiadedesenvolvedores.project_street_wear.excetions.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class
ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    @Autowired
    private CategoriaService categoriaService;

    public List<Produto> findAll() {
        return this.repository.findAll();
    }

    public Produto findByName(String name) {
        Optional<Produto> produto = this.repository.findByName(name);
        if (produto.isEmpty()) throw new NotFoundException("Não existe nenhum produto com esse nome.");
        return produto.get();
    }

    public Produto findById(Integer id) {
        Optional<Produto> produto = this.repository.findById(id);
        if (produto.isEmpty()) throw new NotFoundException("Não existe nenhum produto com esse nome.");
        return produto.get();
    }

    private void existByName(String name) {
        Boolean exist = this.repository.existsByName(name);
        if (exist) throw new ConflictException("Já existe um produto com esse nome.");
    }

    public Produto create(ProdutoCreateDTO dto) {
        this.existByName(dto.getName());
        Categoria categoria = this.categoriaService.findOne(dto.getCategoria());
        Produto produto = new Produto(dto.getName(), dto.getFoto(), categoria, dto.getValue(),  dto.getMark(), dto.getColor());
        return this.repository.save(produto);
    }

    public Produto update(ProdutoCreateDTO dto, Integer id) {
        Produto produto = this.findById(id);
        if (dto.getName() != null && produto.getName() != dto.getName()) {
            this.existByName(dto.getName());
            produto.setName(dto.getName());
        }
        if (dto.getFoto() != null) produto.setFoto(dto.getFoto());
        this.repository.save(produto);
        return produto;
    }

    public Produto delete(Integer id) {
        Produto produto = this.findById(id);
        this.repository.delete(produto);
        return null;
    }
}
