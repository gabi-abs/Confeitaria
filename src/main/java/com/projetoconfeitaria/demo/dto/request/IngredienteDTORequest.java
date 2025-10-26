package com.projetoconfeitaria.demo.dto.request;

public class IngredienteDTORequest {

    private String nome;

    private String quantidade;

    private int status;

    public IngredienteDTORequest() {
    }

    public IngredienteDTORequest(String nome, String quantidade, int status) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.status = status;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(String quantidade) {
        this.quantidade = quantidade;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
