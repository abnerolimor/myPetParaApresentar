package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {

    @Query(value ="select * from Login where user = ? and passowrd = ?", nativeQuery = true) // Consulta nativa para buscar Haustier por bairro
    public Login findByUserAndPassowrd(String user, String passowrd ); // Método para buscar um Haustier pelo nome, retorna um objeto Haustier
} 

