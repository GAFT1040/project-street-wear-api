package com.academiadedesenvolvedores.project_street_wear.produto;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProdutoRepository extends JpaRepository<Produto ,Integer> {
    Optional<Produto> findByName(String name);
    Optional<Produto> findById(Integer id);
    boolean existsByName(String name);
}
