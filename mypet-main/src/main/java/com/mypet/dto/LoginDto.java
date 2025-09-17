package com.mypet.dto;

import com.mypet.modelo.Login;

public class LoginDto {
    
    private Long id;
    private String user;
    private String passowrd;
    
    @Deprecated
    public LoginDto() {
    }

    public LoginDto(String user, String passowrd) {
        this.user = user;
        this.passowrd = passowrd;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassowrd() {
        return passowrd;
    }

    public void setPassowrd(String passowrd) {
        this.passowrd = passowrd;
    }

    public Login novoLogin(){
        return new Login(user, passowrd);
    }

   
    
}
