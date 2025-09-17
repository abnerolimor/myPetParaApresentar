package com.mypet.modelo;

import java.sql.Time;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Agenda {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;
    private Date data;
    private Time Horainicio;
    private Time Horafim;
    private boolean Disponivel;
    
    @Deprecated
    public Agenda() {
    }

    public Agenda(Date data, Time horainicio, Time horafim, boolean disponivel) {
        this.data = data;
        Horainicio = horainicio;
        Horafim = horafim;
        Disponivel = disponivel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public Time getHorainicio() {
        return Horainicio;
    }

    public void setHorainicio(Time horainicio) {
        Horainicio = horainicio;
    }

    public Time getHorafim() {
        return Horafim;
    }

    public void setHorafim(Time horafim) {
        Horafim = horafim;
    }

    public boolean isDisponivel() {
        return Disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        Disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "Agenda [id=" + id + ", data=" + data + ", Horainicio=" + Horainicio + ", Horafim=" + Horafim
                + ", Disponivel=" + Disponivel + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((data == null) ? 0 : data.hashCode());
        result = prime * result + ((Horainicio == null) ? 0 : Horainicio.hashCode());
        result = prime * result + ((Horafim == null) ? 0 : Horafim.hashCode());
        result = prime * result + (Disponivel ? 1231 : 1237);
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
        Agenda other = (Agenda) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (data == null) {
            if (other.data != null)
                return false;
        } else if (!data.equals(other.data))
            return false;
        if (Horainicio == null) {
            if (other.Horainicio != null)
                return false;
        } else if (!Horainicio.equals(other.Horainicio))
            return false;
        if (Horafim == null) {
            if (other.Horafim != null)
                return false;
        } else if (!Horafim.equals(other.Horafim))
            return false;
        if (Disponivel != other.Disponivel)
            return false;
        return true;
    }
    
    


    
}