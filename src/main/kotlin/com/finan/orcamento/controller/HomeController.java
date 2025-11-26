package com.finan.orcamento.controller;

import com.finan.orcamento.model.*;
import com.finan.orcamento.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired private ClienteRepository repCliente;
    @Autowired private UsuarioRepository repUsuario;
    @Autowired private OrcamentoRepository repOrcamento;

    @GetMapping("/")
    public String carregarDashboard(Model model) {
        // Envia formulários vazios
        model.addAttribute("formCliente", new ClienteModel());
        model.addAttribute("formUsuario", new UsuarioModel());
        model.addAttribute("formOrcamento", new OrcamentoModel());

        // Envia as listas para as tabelas e para os Dropdowns (Selects)
        model.addAttribute("listaClientes", repCliente.findAll());
        model.addAttribute("listaUsuarios", repUsuario.findAll());
        model.addAttribute("listaOrcamentos", repOrcamento.findAll());

        return "home";
    }
}