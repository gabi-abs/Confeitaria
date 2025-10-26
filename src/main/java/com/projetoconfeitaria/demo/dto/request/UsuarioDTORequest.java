package com.projetoconfeitaria.demo.dto.request;

import com.projetoconfeitaria.demo.entity.RoleName;

public class UsuarioDTORequest {

    private String login;

    private String senha;

    private int status;

    private RoleName role;

    public UsuarioDTORequest() {
    }

    public UsuarioDTORequest(String login, String senha, int status) {
        this.login = login;
        this.senha = senha;
        this.status = status;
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

    public RoleName getRole() {
        return role;
    }

    public void setRole(RoleName role) {
        this.role = role;
    }
}
