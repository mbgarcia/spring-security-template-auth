package br.com.company.admin.entity;

import jakarta.persistence.*;

@Entity
@Table( name = "TBL_RECURSO")
public class Recurso {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_RECURSO")
    @SequenceGenerator(sequenceName = "SEQ_RECURSO", allocationSize = 1, name = "SEQ_RECURSO")
    private Long id;

    @Column(length = 80)
    private String descricao;

    @Column
    private boolean ativo;

    @Column(length = 255)
    private String url;

    public Recurso() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
