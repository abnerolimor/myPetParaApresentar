package com.mypet.dto;

import com.mypet.modelo.Login;
import com.mypet.modelo.Responsavel;

public class ResponsavelDto {
   
    private String nome;
    private String email;
    private String telefone;
    private String cpf;
    private EnderecoDto enderecoDto;
    private LoginDto loginDto;

    @Deprecated
    public ResponsavelDto() {
    }

    public ResponsavelDto(String nome, String email, String telefone, String cpf, EnderecoDto enderecoDto,LoginDto loginDto) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.cpf = cpf;
        this.enderecoDto = enderecoDto;
        this.loginDto = loginDto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public EnderecoDto getEnderecoDto() {
        return enderecoDto;
    }

    public void setEnderecoDto(EnderecoDto enderecoDto) {
        this.enderecoDto = enderecoDto;
    }

    public LoginDto getLoginDto() {
        return loginDto;
    }

    public void setLoginDto(LoginDto loginDto) {
        this.loginDto = loginDto;
    }

    @Override
    public String toString() {
        return "ResponsavelDto [nome=" + nome + ", email=" + email + ", telefone=" + telefone + ", cpf=" + cpf
                + ", enderecoDto=" + enderecoDto + ", loginDto=" + loginDto + "]";
    }

    public Responsavel novoResponsavel(){
        return new Responsavel(this.nome, this.email, this.telefone, this.cpf, this.enderecoDto.novoEndereco(), this.loginDto.novoLogin());
    }

    public Login novoLogin(){
        return new Login(this.getLoginDto().getUser(), this.getLoginDto().getPassowrd());
    }

    public String enderecoFt(){
        return this.enderecoDto.getRua() + ", " +
        this.enderecoDto.getNumero() + " - " +
        this.enderecoDto.getBairro();
    }

    public String loginFt(){
        return this.loginDto.getUser() + "," +
        this.loginDto.getPassowrd();
    }
}