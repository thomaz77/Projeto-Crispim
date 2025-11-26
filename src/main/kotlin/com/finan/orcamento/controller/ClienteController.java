package com.finan.orcamento.controller;

import com.finan.orcamento.model.ClienteModel;
import com.finan.orcamento.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/app/clientes") // Rota diferente
public class ClienteController {

    @Autowired private ClienteRepository repository;

    @PostMapping("/save")
    public String gravar(ClienteModel cliente) {
        repository.save(cliente);
        return "redirect:/";
    }

    @GetMapping("/del/{id}")
    public String remover(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}