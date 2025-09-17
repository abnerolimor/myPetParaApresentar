package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Loja;

public interface LojaRepository extends JpaRepository<Loja, Long> {

    @Query(value="select * from Loja where nome like ?", nativeQuery = true)
    public Loja findByNome(String nome);
}