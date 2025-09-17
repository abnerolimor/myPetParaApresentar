package com.mypet.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.mypet.dto.PetDto;
import com.mypet.modelo.Pet;
import com.mypet.repository.PetRespository;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/pet")
public class PetController {

    @Autowired
    private PetRespository petRespository;

    @PostMapping(value = "/insert")
    public ResponseEntity<?> insert(@RequestBody PetDto petDto) {
        Pet pet = petDto.novoPet();
        System.out.println(pet.toString());
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/id")
                .buildAndExpand(pet.getId())
                .toUri();
        petRespository.save(pet);
        return ResponseEntity.created(uri).body(pet);

    }

    @GetMapping(value = "/listaPet")
    public List<Pet> findAll() {
        return petRespository.findAll();
    }

    @DeleteMapping(value = "apagar/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        petRespository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/buscar/{id}")
    public ResponseEntity<Pet> findById(@PathVariable Long id) {
        Optional<Pet> PetBank = petRespository.findById(id);
        return ResponseEntity.ok(PetBank.get());
    }

    @GetMapping(value = "/buscarPorBairro/{bairro}")
    public ResponseEntity<Pet> findByResponsavel(@PathVariable String responsavel) {
        Pet PetBank = petRespository.findByResponsavel(responsavel);
        return ResponseEntity.ok(PetBank);

    }

}
