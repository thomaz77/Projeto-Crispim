package com.finan.orcamento.service;

import com.finan.orcamento.model.OrcamentoModel;
import com.finan.orcamento.repositories.OrcamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrcamentoService {

    @Autowired
    private OrcamentoRepository orcamentoRepository;

    public List<OrcamentoModel> buscarTodos() {
        return orcamentoRepository.findAll();
    }

    public void cadastrarOrcamento(OrcamentoModel orcamento) {
        // Validação simples para garantir que salvamos o custo correto
        if (orcamento.getCustoEstimado() == null) {
            throw new RuntimeException("O custo estimado é obrigatório");
        }
        orcamentoRepository.save(orcamento);
    }
    
    public void excluir(Long id) {
        orcamentoRepository.deleteById(id);
    }
}