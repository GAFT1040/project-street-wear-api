package com.academiadedesenvolvedores.project_street_wear.auth.dto;

import com.academiadedesenvolvedores.project_street_wear.usuario.Usuario;

public class LoginResponseDto {
    private String accessToken;
    private Usuario user;

    public String getAccessToken(){ return this.accessToken;}
    public Usuario getUser(){ return this.user;}
    public void setAccessToken(String token){ this.accessToken = token;}
    public void setUser(Usuario user){ this.user = user;}
}