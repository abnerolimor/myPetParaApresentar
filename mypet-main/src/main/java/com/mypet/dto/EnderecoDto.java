package com.mypet.dto;

import com.mypet.modelo.Endereco;

public class EnderecoDto {
    
    private Long id;
    private String rua;
    private String numero;
    private String bairro;
    private String cep;
    private String complemento;

    public EnderecoDto() {
    }

    public EnderecoDto(String rua, String numero, String bairro, String cep, String complemento) {
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cep = cep;
        this.complemento = complemento;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    
    @Override
    public String toString() {
        return "EnderecoDto [id=" + id + ", rua=" + rua + ", numero=" + numero + ", bairro=" + bairro + ", cep=" + cep
                + ", complemento=" + complemento + "]";
    }

    public Endereco novoEndereco() {
        return new Endereco(rua, numero, bairro, cep, complemento);
    }

    public String enderecoNovo() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'enderecoNovo'");
    }
    
}
