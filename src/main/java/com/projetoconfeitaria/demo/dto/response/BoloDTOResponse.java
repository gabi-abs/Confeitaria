package com.projetoconfeitaria.demo.dto.response;

public class BoloDTOResponse {

    private Integer id;

    private String nome;

    private String descricao;

    private int status;

    public BoloDTOResponse() {
    }

    public BoloDTOResponse(Integer id, String nome, String descricao, int status) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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
