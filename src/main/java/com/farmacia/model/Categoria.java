package com.farmacia.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O atributo Nome é obrigatório!")
    @Size(min = 5, max = 100, message = "O atributo Nome deve ter entre 5 e 100 caracteres!")
    private String nome;

    @NotBlank(message = "O atributo Descrição é obrigatório!")
    @Size(min = 10, max = 255, message = "O atributo Descrição deve ter entre 10 e 255 caracteres!")
    private String descricao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}