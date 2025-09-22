package com.academiadedesenvolvedores.project_street_wear.pedido.entitys;

import com.academiadedesenvolvedores.project_street_wear.enums.PedidoStatus;
import com.academiadedesenvolvedores.project_street_wear.usuario.Usuario;
import jakarta.persistence.*;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(name = "valor_total",precision = 10, scale = 2)
    private BigDecimal valor_total;

    @Column(name = "quantidade_total", nullable = false)
    private Integer quantidade_total;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PedidoStatus status = PedidoStatus.AGUARDANDO;

    @Column(name = "pagamentoId")
    private String pagamentId;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PedidoItems> items;

    public Integer getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public BigDecimal getValor_total() {
        return valor_total;
    }

    public void setValor_total(BigDecimal valor_total) {
        this.valor_total = valor_total;
    }

    public Integer getQuantidade_total() {
        return quantidade_total;
    }

    public void setQuantidade_total(Integer quantidade_total) {
        this.quantidade_total = quantidade_total;
    }

    public PedidoStatus getStatus() {
        return status;
    }

    public void setStatus(PedidoStatus status) {
        this.status = status;
    }

    public List<PedidoItems> getItems() {
        return items;
    }

    public void setItems(List<PedidoItems> items) {
        this.items = items;
    }

    public String getPagamentId() {
        return pagamentId;
    }

    public void setPagamentId(String pagamentId) {
        this.pagamentId = pagamentId;
    }
}
