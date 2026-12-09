package com.senai.chamados.service;

import com.senai.chamados.exception.RecursoNaoEncontradoException;
import com.senai.chamados.model.Categoria;
import com.senai.chamados.model.Chamado;
import com.senai.chamados.model.Status;
import com.senai.chamados.repository.CategoriaRepository;
import com.senai.chamados.repository.ChamadoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final CategoriaRepository categoriaRepository;

    public ChamadoService(ChamadoRepository chamadoRepository, CategoriaRepository categoriaRepository) {
        this.chamadoRepository = chamadoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public Chamado criar(Chamado chamado, Long categoriaId) {
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria nao encontrada"));

        chamado.setCategoria(categoria);
        chamado.setStatus(Status.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());

        return chamadoRepository.save(chamado);
    }

    public List<Chamado> listar() {
        return chamadoRepository.findAll();
    }

    public Chamado buscarPorId(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado nao encontrado"));
    }

    public Chamado atualizar(Long id, Chamado dados, Long categoriaId) {
        Chamado chamado = buscarPorId(id);

        chamado.setTitulo(dados.getTitulo());
        chamado.setDescricao(dados.getDescricao());
        chamado.setLocal(dados.getLocal());
        chamado.setPrioridade(dados.getPrioridade());
        chamado.setStatus(dados.getStatus());

        Categoria categoria = categoriaRepository.findById(categoriaId).orElse(null);
        chamado.setCategoria(categoria);

        return chamadoRepository.save(chamado);
    }

    public void excluir(Long id) {
        Chamado chamado = buscarPorId(id);
        chamadoRepository.delete(chamado);
    }
}
