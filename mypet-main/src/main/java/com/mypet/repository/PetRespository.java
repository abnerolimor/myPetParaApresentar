
package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mypet.modelo.Pet;

public interface PetRespository extends JpaRepository<Pet, Long> {

    @Query(value = "select * from Pet where responsavel like ?", nativeQuery = true) // Consulta nativa para buscar
                                                                                     // Pet por bairro
    public Pet findByResponsavel(String responsavel); // Método para buscar um Pet pelo nome, retorna um objeto
                                                      // Pet

}
