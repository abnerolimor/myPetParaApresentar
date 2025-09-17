package com.mypet.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Catalogo { 
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String item;
    private String Descricao;
    
    @Deprecated
    public Catalogo() {
    }

    public Catalogo(String item, String descricao) {
      this.item = item;
      Descricao = descricao;
    }

    public Long getId() {
      return id;
    }

    public void setId(Long id) {
      this.id = id;
    }

    public String getItem() {
      return item;
    }

    public void setItem(String item) {
      this.item = item;
    }

    public String getDescricao() {
      return Descricao;
    }

    public void setDescricao(String descricao) {
      Descricao = descricao;
    }

    @Override
    public String toString() {
        return "Catalogo [id=" + id + ", item=" + item + ", Descricao=" + Descricao + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((item == null) ? 0 : item.hashCode());
        result = prime * result + ((Descricao == null) ? 0 : Descricao.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Catalogo other = (Catalogo) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (item == null) {
            if (other.item != null)
                return false;
        } else if (!item.equals(other.item))
            return false;
        if (Descricao == null) {
            if (other.Descricao != null)
                return false;
        } else if (!Descricao.equals(other.Descricao))
            return false;
        return true;
    }

    

 
}
