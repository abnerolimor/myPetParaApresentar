package com.mypet.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.mypet.dto.ResponsavelDto;
import com.mypet.modelo.Endereco;
import com.mypet.modelo.Login;
import com.mypet.modelo.Responsavel;
import com.mypet.repository.EnderecoRepository;
import com.mypet.repository.LoginRepository;
import com.mypet.repository.ResponsavelRepository;


@RestController
@CrossOrigin("*")
@RequestMapping("/responsavel")
public class ResponsavelController {

    @Autowired
    private ResponsavelRepository responsavelRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

     @Autowired
     private LoginRepository loginRepository;

    // LISTAR TODOS
    @GetMapping
    public List<Responsavel> listarTodos() {
        return responsavelRepository.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Responsavel> buscarPorId(@PathVariable Long id) {
        Optional<Responsavel> responsavel = responsavelRepository.findById(id);
        return responsavel.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // BUSCAR POR NOME
    @GetMapping("/nome/{nome}")
    public ResponseEntity<Responsavel> buscarPorNome(@PathVariable String nome) {
        Responsavel responsavel = responsavelRepository.findByNome(nome);
        if (responsavel == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(responsavel);
    }

     @PostMapping("/cadresponsavel") // injeção de dependência
    public ResponseEntity<?> cadresponsavel(@RequestBody ResponsavelDto responsavelDto) {
        //tive que passar um por um porque o findByendereco nao aceitava so uma strig como na funçao enderecoFt
        Endereco endereco =  Optional.ofNullable(                              
                        enderecoRepository.findByEndereco(  
                            responsavelDto.getEnderecoDto().getRua(),
                            responsavelDto.getEnderecoDto().getBairro(),
                            responsavelDto.getEnderecoDto().getNumero()
                         ) )                                    
                        .orElseGet(() -> enderecoRepository.save(responsavelDto.getEnderecoDto().novoEndereco()));
                    
        Login login = Optional.ofNullable( loginRepository.findByUserAndPassowrd(
        responsavelDto.getLoginDto().getUser(),
        responsavelDto.getLoginDto().getPassowrd()
        ))
        .orElseGet(() -> loginRepository.save(responsavelDto.getLoginDto().novoLogin()));


        // 3) verfica se a materia existe (pela lógica do seu repositório)
        return  Optional.ofNullable(                              
                        
                        responsavelRepository.findByNome( responsavelDto.getNome() ) )
                        
                        .map(m -> ResponseEntity.status(HttpStatus.CONFLICT).body(m))
                        
                        .orElseGet( () -> { 
                            
                            Responsavel responsavelNova = responsavelDto.novoResponsavel();

                            responsavelNova.setEndereco(endereco);

                            responsavelNova.setLogin(login);
                            
                            Responsavel responsavelSalva = responsavelRepository.save(responsavelNova);

                            URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                    .path("/{id}")
                                    .buildAndExpand(responsavelNova.getId())
                                    .toUri();
                            return ResponseEntity.created(uri).body(responsavelNova);
                            
                        });       
    }

    // // INSERIR NOVO ou create
    // @PostMapping(value = "/inserirresponsavel")
    // public ResponseEntity<Responsavel> criar(@RequestBody ResponsavelDto dto) {
    //     Responsavel responsavel = dto.novoResponsavel();
    //     responsavelRepository.save(responsavel);

    //     URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
    //             .path("/{id}")
    //             .buildAndExpand(responsavel.getId())
    //             .toUri();

    //     return ResponseEntity.created(uri).body(responsavel);
    // }

    // Upadate
    @PutMapping("/{id}")
    public ResponseEntity<Responsavel> atualizar(@PathVariable Long id, @RequestBody ResponsavelDto dto) {
        Optional<Responsavel> responsavelOptional = responsavelRepository.findById(id);

        if (!responsavelOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Responsavel responsavel = responsavelOptional.get();
        responsavel.setNome(dto.getNome());

        responsavelRepository.save(responsavel);
        return ResponseEntity.ok(responsavel);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar (@PathVariable Long id) {
        if (!responsavelRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        responsavelRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
