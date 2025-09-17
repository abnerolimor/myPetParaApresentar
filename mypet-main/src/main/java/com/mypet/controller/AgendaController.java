package com.mypet.controller;


import java.net.URI;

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

import com.mypet.dto.AgendaDto;
import com.mypet.modelo.Agenda;
import com.mypet.repository.AgendaRepository;


@RestController
@CrossOrigin("*")
@RequestMapping(value = "/agenda")
public class AgendaController {

    @Autowired
    private AgendaRepository agendaRepository;

    @GetMapping(value = "/imprimir/id")
    public void imprimir(){
        System.out.println("chamou o metodo imprimir");
    }  
    
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        agendaRepository.deleteById((id));
        return ResponseEntity.noContent().build();
    }

    @PostMapping(value = "/inserir")
  public ResponseEntity<?> insert(@RequestBody AgendaDto agendaDto) {
    Agenda agenda = agendaDto.novoAgenda();
    System.out.println(agenda.toString());
    URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(agenda.getId())
        .toUri();
    agendaRepository.save(agenda);
    return ResponseEntity.created(uri).body(agenda);
  }

    //  @GetMapping( value = "/{buscar/consultarporHorainicio}")
    // public ResponseEntity<Agenda> consultarPorHoraInicio (@PathVariable Time horainicio){
    //     Agenda ConsultarporHorainicio = agendaRepository.findByHorainicio(horainicio);

    //       return ResponseEntity.ok(ConsultarporHorainicio);
    // } 
    
}
