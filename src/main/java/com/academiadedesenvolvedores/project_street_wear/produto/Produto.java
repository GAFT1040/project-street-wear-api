package com.academiadedesenvolvedores.project_street_wear.produto;

import com.academiadedesenvolvedores.project_street_wear.categoria.Categoria;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 150)
    private String name;

    @Column(nullable = true)
    private String foto;

    @JoinColumn(nullable = false)
    @ManyToOne(fetch = FetchType.EAGER)
    private Categoria categoria;

    @Column(nullable = false)
    private BigDecimal value;

    @Column(length = 150, nullable = false)
    private String mark;

    @Column(nullable = false)
    private String color;

    public Produto() {
    }

    public Produto(String name, String foto, Categoria categoria, BigDecimal value, String mark, String color) {
        this.setName(name);
        this.setFoto(foto);
        this.setCategoria(categoria);
        this.setValue(value);
        this.setMark(mark);
        this.setColor(color);
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
