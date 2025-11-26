package com.finan.orcamento.controller;

import com.finan.orcamento.model.OrcamentoModel;
import com.finan.orcamento.repositories.OrcamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/app/orcamentos")
public class OrcamentoController {

    @Autowired private OrcamentoRepository repository;

    @PostMapping("/save")
    public String gravar(OrcamentoModel orcamento) {
        // Validação simples para limpar relacionamentos vazios
        if(orcamento.getCliente() != null && orcamento.getCliente().getId() == null) {
            orcamento.setCliente(null);
        }
        if(orcamento.getUsuario() != null && orcamento.getUsuario().getId() == null) {
            orcamento.setUsuario(null);
        }
        repository.save(orcamento);
        return "redirect:/";
    }
}