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


import com.mypet.dto.LoginDto;
import com.mypet.modelo.Login;
import com.mypet.repository.LoginRepository;


@RestController
@CrossOrigin("*")
@RequestMapping( value = "/login")
public class LoginController {

    @Autowired
    private LoginRepository loginRepository;


        @GetMapping(value = "/listaLogin")
    public List<Login> findAll() {
        return loginRepository.findAll();
    }

    // @PostMapping(value = "/insertDeLogin")
    // public ResponseEntity<?> insert(@RequestBody LoginDto loginDto){
    //     Login login = loginDto.novoLogin();
    //     System.out.println(login.toString());
    //     URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
    //                                     .path("/id")
    //                                     .buildAndExpand(login.getId())
    //                                     .toUri();
    //     loginRepository.save(login);
    //     return ResponseEntity.created(uri).body(login); 

    // }

    @PostMapping(value = "/cadlogin")
    public ResponseEntity<?> cadlogin(@RequestBody LoginDto loginDto){

         Login loginDoBanco = loginRepository.findByUserAndPassowrd(loginDto.getUser(), loginDto.getPassowrd());

        if (loginDoBanco != null) {
            System.out.println("Ja cadastrado");
        } else {
            loginRepository.save(loginDto.novoLogin()); 
        }

       
       
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                                        .path("/id")
                                        .buildAndExpand(loginDoBanco.getId())
                                        .toUri();
       return ResponseEntity.created(uri).body(loginDoBanco); 

    }


    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        loginRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/achar/{id}")
    public ResponseEntity<Login> findById(@PathVariable Long id) {
        Optional<Login> loginBank = loginRepository.findById(id);
        return ResponseEntity.ok(loginBank.get());
    }

    // @GetMapping(value = "/acharPorUser/{user}")
    // public ResponseEntity<Login> findByUser(@PathVariable String user ) {
    //     Login loginBank = loginRepository.findByUser(user);
    //     return ResponseEntity.ok(loginBank);
    // }


}
