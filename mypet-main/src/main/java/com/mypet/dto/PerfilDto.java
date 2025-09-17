package com.mypet.dto;

import com.mypet.modelo.Perfil;

public class PerfilDto {

    private long id;
    private String fotoUrl;

    @Deprecated
    public PerfilDto() {
    }

    public PerfilDto(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }

    public String getFotoUrl() {
        return fotoUrl;
    }

    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Perfil novoPerfil() {
        return new Perfil(fotoUrl);
    }

}