package com.senai.chamados.dto;

public class CategoriaResumo {

    private Long id;
    private String nome;

    public CategoriaResumo(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
