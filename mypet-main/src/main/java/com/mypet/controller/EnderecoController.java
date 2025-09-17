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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.mypet.dto.EnderecoDto;
import com.mypet.modelo.Endereco;
import com.mypet.repository.EnderecoRepository;

@CrossOrigin("*")
@RestController
@RequestMapping( value = "/endereco")
public class EnderecoController {
    
    @Autowired
    private EnderecoRepository enderecoRepository;


    @GetMapping(value = "/listaEndereco")
    public List<Endereco> findAll() {
        return enderecoRepository.findAll();
    }

    // @PostMapping(value = "/cadendereco")
    // public ResponseEntity<?> cadendereco(@RequestBody EnderecoDto enderecoDto) {
    
    //     // Verifica se já existe endereço com os mesmos dados
    //     Endereco existente = enderecoRepository.findByEndereco(
    //             enderecoDto.getRua(),
    //             enderecoDto.getBairro(),
    //             enderecoDto.getNumero()
    //     );
    
    //     if (existente != null) {
    //         // Conflito - endereço já existe
    //         return ResponseEntity.status(HttpStatus.CONFLICT).body(existente);
    //     }
    
    //     // Caso não exista, cria um novo
    //     Endereco enderecoNovo = enderecoDto.novoEndereco();
    //     Endereco enderecoSalvo = enderecoRepository.save(enderecoNovo);
    
    //     URI uri = ServletUriComponentsBuilder
    //             .fromCurrentRequest()
    //             .path("/{id}")
    //             .buildAndExpand(enderecoSalvo.getId())
    //             .toUri();
    
    //     return ResponseEntity.created(uri).body(enderecoSalvo);
    // }
    


    // @PostMapping(value = "/cadendereco")
    // public ResponseEntity<?> insert(@RequestBody EnderecoDto enderecoDto){

    //         Endereco enderecoDoBanco = enderecoRepository.findByEndereco(
    //         enderecoDto.getRua(), 
    //         enderecoDto.getBairro(), 
    //         enderecoDto.getNumero()
    //         );
                                                       
    //     if (enderecoDoBanco != null) {
    //         System.out.println("Endereço já cadastrado no sistema");
    //     } else {
    //         enderecoDto.novoEndereco();
    //         enderecoRepository.save(enderecoDoBanco);
            
    //     }

       
       
    //     URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
    //                                     .path("/id")
    //                                     .buildAndExpand(enderecoDoBanco.getId())
    //                                     .toUri();
    //    return ResponseEntity.created(uri).body(enderecoDoBanco); 

    // }

    @PostMapping(value = "/cadendereco")
    public ResponseEntity<?> cadendereco(@RequestBody EnderecoDto enderecoDto){

         Endereco enderecoDoBanco = enderecoRepository.findByEndereco(enderecoDto.getRua(), enderecoDto.getBairro(), enderecoDto.getNumero());

        if (enderecoDoBanco != null) {
            System.out.println("Endereço já cadastrado no sistema");
        } else {
            enderecoRepository.save( enderecoDto.novoEndereco()); 
        }

       
       
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                        .path("{/id}")
                                        .buildAndExpand(enderecoDoBanco.getId())
                                        .toUri();
       return ResponseEntity.created(uri).body(enderecoDoBanco); 

    }



    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        enderecoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/findById/{id}")
    public ResponseEntity<Endereco> findById(@PathVariable Long id) {
        Optional<Endereco> EnderecoBank = enderecoRepository.findById(id);
        return ResponseEntity.ok(EnderecoBank.get());
    }

    // @GetMapping(value = "/findByBairro/{bairro}")
    // public ResponseEntity<Endereco> findByBairro(@PathVariable String bairro ) {
    //     Endereco EnderecoBank = enderecoRepository.findByRua(bairro);
    //     return ResponseEntity.ok(EnderecoBank);
    // }

   @PutMapping(value = "/UpEndereco/{id}")
    public ResponseEntity<Endereco> UpEndereco(@PathVariable long id, @RequestBody EnderecoDto enderecoDto) {
    Optional<Endereco> enderecoExistente = enderecoRepository.findById(id);

    if (enderecoExistente.isEmpty()) {
        return ResponseEntity.notFound().build();
    }

    Endereco endereco = enderecoExistente.get();


    endereco.setRua(enderecoDto.getRua());
    endereco.setNumero(enderecoDto.getNumero());
    endereco.setBairro(enderecoDto.getBairro());
    endereco.setCep(enderecoDto.getCep());
    endereco.setComplementos(enderecoDto.getComplemento());
  
    Endereco enderecoAtualizado = enderecoRepository.save(endereco);

    return ResponseEntity.ok(enderecoAtualizado);
}

   


}
