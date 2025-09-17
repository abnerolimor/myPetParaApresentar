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

import com.mypet.dto.LojaDto;
import com.mypet.modelo.Loja;
import com.mypet.repository.LojaRepository;


@RestController
@CrossOrigin("*")
@RequestMapping(value = "/loja")
public class LojaController {

    @Autowired
    private LojaRepository lojaRepository;

    @GetMapping(value = "/listaLoja")
    public List<Loja> findAll() {
        return lojaRepository.findAll();
    }

    @PostMapping(value = "/insert")
    public ResponseEntity<?> insert(@RequestBody LojaDto lojaDto) {
        Loja loja = lojaDto.novaLoja(); // Corrigido: método começa com letra minúscula
        System.out.println(loja.toString());

        lojaRepository.save(loja); // Salvar antes de criar o URI, se o ID for gerado

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(loja.getId())
                .toUri();

        return ResponseEntity.created(uri).body(loja);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        lojaRepository.deleteById(id); // Corrigido: nome correto
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/achar/{id}")
    public ResponseEntity<Loja> findById(@PathVariable Long id) {
        Optional<Loja> lojaBank = lojaRepository.findById(id); // Corrigido
        return lojaBank.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
    }
}





