package com.mypet.dto;

import com.mypet.modelo.Venda;

public class VendaDto {
   private String loja;
   private String valorTotal;
   private String valorItem;
   private String dataCompra;
   private String formaPagamento;
   private String status;
  
   @Deprecated
   public VendaDto() {
   }

   public VendaDto(String loja, String valorTotal, String valorItem, String dataCompra, String formaPagamento,
        String status) {
    this.loja = loja;
    this.valorTotal = valorTotal;
    this.valorItem = valorItem;
    this.dataCompra = dataCompra;
    this.formaPagamento = formaPagamento;
    this.status = status;
   }

   public String getLoja() {
    return loja;
   }

   public void setLoja(String loja) {
    this.loja = loja;
   }

   public String getValorTotal() {
    return valorTotal;
   }

   public void setValorTotal(String valorTotal) {
    this.valorTotal = valorTotal;
   }

   public String getValorItem() {
    return valorItem;
   }

   public void setValorItem(String valorItem) {
    this.valorItem = valorItem;
   }

   public String getDataCompra() {
    return dataCompra;
   }

   public void setDataCompra(String dataCompra) {
    this.dataCompra = dataCompra;
   }

   public String getFormaPagamento() {
    return formaPagamento;
   }

   public void setFormaPagamento(String formaPagamento) {
    this.formaPagamento = formaPagamento;
   }

   public String getStatus() {
    return status;
   }

   public void setStatus(String status) {
    this.status = status;
   }

     public Venda novoVenda() {
        return new Venda (loja, valorItem, valorTotal, dataCompra, formaPagamento, status);
    }
   

    
}
