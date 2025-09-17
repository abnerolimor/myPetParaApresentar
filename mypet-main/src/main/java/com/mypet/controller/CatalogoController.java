package com.mypet.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mypet.modelo.Catalogo;
import com.mypet.repository.CatalogoRepository;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/Catalogo")
public class CatalogoController {
    @Autowired
    private CatalogoRepository catalogoRepository;

    @GetMapping(value = "/ListaCatalogo")
    public List<Catalogo> findAll() {
        return catalogoRepository.findAll();
    }

    @DeleteMapping(value = "/{Id}")
    public ResponseEntity<Void> delete (@PathVariable Long id) {
        catalogoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/procurarporId/id")
    public ResponseEntity<Catalogo> findById(@PathVariable Long id) {
        Optional <Catalogo> CatalogoBank = catalogoRepository.findById(id);
        return ResponseEntity.ok(CatalogoBank.get());
    }

}
    
    
