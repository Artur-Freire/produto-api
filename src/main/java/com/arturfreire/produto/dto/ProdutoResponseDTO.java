package com.arturfreire.produto.dto;

import java.math.BigDecimal;

public record ProdutoResponseDTO(
        Long id,
        String nome,
        String marca,
        String modelo, BigDecimal preco,
        Integer quantidade) {}
