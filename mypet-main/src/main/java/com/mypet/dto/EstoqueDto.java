package com.mypet.dto;
import com.mypet.modelo.Estoque;

public class EstoqueDto {
    
    private Long id;
    private Double valorUnitario;
    private int quantidade;

    @Deprecated
    public EstoqueDto() {
    }

    public EstoqueDto(Double valorUnitario, int quantidade) {
        this.valorUnitario = valorUnitario;
        this.quantidade = quantidade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(Double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

   public Estoque novoEstoque(){
    return new Estoque(valorUnitario, quantidade);
   }

    

}
