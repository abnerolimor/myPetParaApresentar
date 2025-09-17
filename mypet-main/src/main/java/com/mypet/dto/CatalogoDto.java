package com.mypet.dto;

import com.mypet.modelo.Catalogo;

public class CatalogoDto {
    
    private long Id;
    private String  Item; 
    private String Descricao;
    
    public CatalogoDto() {
    }

    public CatalogoDto(String item, String descricao) {
        Item = item;
        Descricao = descricao;
    }

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public String getItem() {
        return Item;
    }

    public void setItem(String item) {
        Item = item;
    }

    public String getDescricao() {
        return Descricao;
    }

    public void setDescricao(String descricao) {
        Descricao = descricao;
    }

    public Catalogo novoCatalogo(){
        return new Catalogo(Item, Descricao);
    }
        
    }

