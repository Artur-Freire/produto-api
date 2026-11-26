package com.arturfreire.produto.dto;

public record ProdutoResponse(Long id, String nome,String marca, String modelo, double preco, Integer quantidade) {}
