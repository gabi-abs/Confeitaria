package com.projetoconfeitaria.demo.dto.response;

public class IngredienteDTOResponse {

    private Integer id;

    private String nome;

    private String quantidade;

    private int status;


    public IngredienteDTOResponse() {
    }

    public IngredienteDTOResponse(int status, String quantidade, String nome, Integer id) {
        this.status = status;
        this.quantidade = quantidade;
        this.nome = nome;
        this.id = id;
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
