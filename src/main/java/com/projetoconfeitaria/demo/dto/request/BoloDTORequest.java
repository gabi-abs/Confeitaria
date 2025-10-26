package com.projetoconfeitaria.demo.dto.request;

public class BoloDTORequest {

    private String nome;

    private String descricao;

    private int status;

    public BoloDTORequest() {
    }

    public BoloDTORequest(String nome, String descricao, int status) {
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
