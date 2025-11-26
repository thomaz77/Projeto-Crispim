package com.finan.orcamento.controller;

import com.finan.orcamento.model.UsuarioModel;
import com.finan.orcamento.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/app/usuarios")
public class UsuarioController {

    @Autowired private UsuarioRepository repository;

    @PostMapping("/save")
    public String gravar(UsuarioModel usuario) {
        repository.save(usuario);
        return "redirect:/";
    }

    @GetMapping("/del/{id}")
    public String remover(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}