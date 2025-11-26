package com.finan.orcamento.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "tb_cliente_sistema") // Nome da tabela diferente
public class ClienteModel implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    // Mudamos os nomes das variáveis para diferenciar
    private String nomeCompleto; 
    private String documentoPessoal; // antigo cpf

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<OrcamentoModel> projetos;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }
    public String getDocumentoPessoal() { return documentoPessoal; }
    public void setDocumentoPessoal(String documentoPessoal) { this.documentoPessoal = documentoPessoal; }
}