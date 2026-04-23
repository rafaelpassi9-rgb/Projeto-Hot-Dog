package com.joaozinho.backend.dto;

public class RelatorioItemDTO {

    private String nomeProduto;
    private Long quantidadeVendida;

    // Construtor que o Java vai usar para preencher os dados
    public RelatorioItemDTO(String nomeProduto, Long quantidadeVendida) {
        this.nomeProduto = nomeProduto;
        this.quantidadeVendida = quantidadeVendida;
    }

    // Getters e Setters
    public String getNomeProduto() { return nomeProduto; }
    public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }

    public Long getQuantidadeVendida() { return quantidadeVendida; }
    public void setQuantidadeVendida(Long quantidadeVendida) { this.quantidadeVendida = quantidadeVendida; }
}