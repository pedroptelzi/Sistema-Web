package com.senai.chamados.dto;

import com.senai.chamados.model.Prioridade;
import com.senai.chamados.model.Status;
import java.time.LocalDateTime;

public class ChamadoResponse {

    private Long id;
    private String titulo;
    private String descricao;
    private String local;
    private Prioridade prioridade;
    private Status status;
    private LocalDateTime dataAbertura;
    private CategoriaResumo categoria;

    public ChamadoResponse(Long id, String titulo, String descricao, String local,
                           Prioridade prioridade, Status status, LocalDateTime dataAbertura,
                           CategoriaResumo categoria) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.local = local;
        this.prioridade = prioridade;
        this.status = status;
        this.dataAbertura = dataAbertura;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getLocal() {
        return local;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public CategoriaResumo getCategoria() {
        return categoria;
    }
}
