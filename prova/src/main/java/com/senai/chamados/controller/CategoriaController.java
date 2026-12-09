package com.senai.chamados.controller;

import com.senai.chamados.dto.CategoriaRequest;
import com.senai.chamados.dto.CategoriaResponse;
import com.senai.chamados.model.Categoria;
import com.senai.chamados.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public CategoriaResponse cadastrar(@RequestBody @Valid CategoriaRequest request) {
        Categoria categoria = new Categoria();
        categoria.setNome(request.getNome());
        categoria.setDescricao(request.getDescricao());

        Categoria salva = categoriaService.salvar(categoria);
        return new CategoriaResponse(salva.getId(), salva.getNome(), salva.getDescricao());
    }

    @GetMapping
    public List<CategoriaResponse> listar() {
        List<CategoriaResponse> resposta = new ArrayList<>();
        for (Categoria categoria : categoriaService.listar()) {
            resposta.add(new CategoriaResponse(categoria.getId(), categoria.getNome(), categoria.getDescricao()));
        }
        return resposta;
    }
}
