package com.mypet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import com.mypet.modelo.Catalogo;

public interface  CatalogoRepository extends JpaRepository<Catalogo, Long> {

    @Query(value ="SELECT * FROM catalogo WHERE horainicio LIKE ?1", nativeQuery = true)
    Catalogo findByHorainicio(String horainicio);
    
}
    