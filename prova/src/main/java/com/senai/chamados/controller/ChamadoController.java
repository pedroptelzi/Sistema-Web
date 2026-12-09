package com.senai.chamados.controller;

import com.senai.chamados.dto.CategoriaResumo;
import com.senai.chamados.dto.ChamadoRequest;
import com.senai.chamados.dto.ChamadoResponse;
import com.senai.chamados.model.Categoria;
import com.senai.chamados.model.Chamado;
import com.senai.chamados.service.ChamadoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoService chamadoService;

    public ChamadoController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @PostMapping
    public ChamadoResponse cadastrar(@RequestBody @Valid ChamadoRequest request) {
        Chamado chamado = new Chamado();
        chamado.setTitulo(request.getTitulo());
        chamado.setDescricao(request.getDescricao());
        chamado.setLocal(request.getLocal());
        chamado.setPrioridade(request.getPrioridade());

        Chamado salvo = chamadoService.criar(chamado, request.getCategoriaId());
        return montarResposta(salvo);
    }

    @GetMapping
    public List<ChamadoResponse> listar() {
        List<ChamadoResponse> resposta = new ArrayList<>();
        for (Chamado chamado : chamadoService.listar()) {
            resposta.add(montarResposta(chamado));
        }
        return resposta;
    }

    @GetMapping("/{id}")
    public ChamadoResponse buscar(@PathVariable Long id) {
        return montarResposta(chamadoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ChamadoResponse atualizar(@PathVariable Long id, @RequestBody @Valid ChamadoRequest request) {
        Chamado dados = new Chamado();
        dados.setTitulo(request.getTitulo());
        dados.setDescricao(request.getDescricao());
        dados.setLocal(request.getLocal());
        dados.setPrioridade(request.getPrioridade());
        dados.setStatus(request.getStatus());

        Chamado atualizado = chamadoService.atualizar(id, dados, request.getCategoriaId());
        return montarResposta(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        chamadoService.excluir(id);
        return ResponseEntity.ok().build();
    }

    private ChamadoResponse montarResposta(Chamado chamado) {
        CategoriaResumo categoria = null;
        Categoria c = chamado.getCategoria();
        if (c != null) {
            categoria = new CategoriaResumo(c.getId(), c.getNome());
        }
        return new ChamadoResponse(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getDescricao(),
                chamado.getLocal(),
                chamado.getPrioridade(),
                chamado.getStatus(),
                chamado.getDataAbertura(),
                categoria);
    }
}
