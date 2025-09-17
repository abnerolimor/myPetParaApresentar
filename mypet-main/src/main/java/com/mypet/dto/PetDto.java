package com.mypet.dto;

import com.mypet.modelo.Pet;

public class PetDto {

    private Long id;
    private String nome;
    private String idade;
    private String raca;
    private String porte;
    private String sexo;
    private String responsavel;
    private String cor;

    @Deprecated
    public PetDto() {
    }

    public PetDto(String nome, String idade, String raca, String porte, String sexo, String responsavel, String cor) {
        this.nome = nome;
        this.idade = idade;
        this.raca = raca;
        this.porte = porte;
        this.sexo = sexo;
        this.responsavel = responsavel;
        this.cor = cor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIdade() {
        return idade;
    }

    public void setIdade(String idade) {
        this.idade = idade;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Pet novoPet() {
        return new Pet(nome, idade, raca, porte, sexo, responsavel, cor);
    }

}
