package com.finan.orcamento.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "tb_usuario_sistema")
public class UsuarioModel implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String loginAcesso; // antigo nomeUsuario
    private String registroGeral; // antigo rg
    private String cadastroPessoa; // antigo cpf
    private String filiacao; // antigo nomeMae

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLoginAcesso() { return loginAcesso; }
    public void setLoginAcesso(String loginAcesso) { this.loginAcesso = loginAcesso; }
    public String getRegistroGeral() { return registroGeral; }
    public void setRegistroGeral(String registroGeral) { this.registroGeral = registroGeral; }
    public String getCadastroPessoa() { return cadastroPessoa; }
    public void setCadastroPessoa(String cadastroPessoa) { this.cadastroPessoa = cadastroPessoa; }
    public String getFiliacao() { return filiacao; }
    public void setFiliacao(String filiacao) { this.filiacao = filiacao; }
}