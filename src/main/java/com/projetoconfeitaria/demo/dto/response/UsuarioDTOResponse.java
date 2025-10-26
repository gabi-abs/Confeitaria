package com.projetoconfeitaria.demo.dto.response;

public class UsuarioDTOResponse {

    private Integer id;

    private String login;

    private String senha;

    private int status;

    public UsuarioDTOResponse() {
    }

    public UsuarioDTOResponse(Integer id, String login, String senha, int status) {
        this.id = id;
        this.login = login;
        this.senha = senha;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
