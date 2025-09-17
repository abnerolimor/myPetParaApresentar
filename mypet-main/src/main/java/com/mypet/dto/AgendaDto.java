package com.mypet.dto;

import java.sql.Time;
import java.util.Date;

import com.mypet.modelo.Agenda;

public class AgendaDto {
    private Long id;
    private Date data;
    private Time Horainicio;
    private Time Horafim;
    private boolean Disponivel;
    
    public AgendaDto() {
    }

    public AgendaDto(Date data, Time horainicio, Time horafim, boolean disponivel) {
        data = data;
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

    public Agenda novoAgenda(){
        return new Agenda(data, Horainicio, Horafim, Disponivel);
    }
}