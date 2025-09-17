package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Endereco;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {

    @Query(value ="select * from endereco where rua = ? and bairro = ? and numero = ?", nativeQuery = true) // Consulta nativa para buscar Haustier por bairro
    public Endereco findByEndereco(String rua, String bairro, String numero); // Método para buscar um Haustier pelo nome, retorna um objeto Haustier

}

    

