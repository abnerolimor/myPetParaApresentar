package com.mypet.repository;

import java.sql.Time;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Agenda;

public interface AgendaRepository extends JpaRepository<Agenda, Long>{
    
    @Query(value ="select * from Agenda where horainicio like ?", nativeQuery  = true)
    public Agenda findByHorainicio (Time Horainicio); 
}
