package com.finan.orcamento.controller;

import com.finan.orcamento.model.OrcamentoModel;
import com.finan.orcamento.repositories.OrcamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/relatorios") // Rota API diferente
public class RelatorioController {

    @Autowired private OrcamentoRepository repository;

    @GetMapping("/datas")
    public List<OrcamentoModel> filtrarDatas(@RequestParam LocalDate inicio, @RequestParam LocalDate fim) {
        return repository.findByDataLancamentoBetween(inicio, fim);
    }

    @GetMapping("/valores")
    public List<OrcamentoModel> filtrarValores(@RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return repository.findByCustoEstimadoBetween(min, max);
    }
}