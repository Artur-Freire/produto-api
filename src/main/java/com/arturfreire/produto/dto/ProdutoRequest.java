package com.arturfreire.produto.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProdutoRequest(
        @NotBlank(message = "O nome é obrigatório")
        String nome,
        @NotBlank(message = "A marca é obrigatória")
        String marca,

        @NotBlank(message = "O modelo é obrigatório")
        String modelo,


        @NotNull(message = "O preço é obrigatório")
        @Min(value = 0, message = "Preço inválido")
        Double preco,

        @NotNull(message = "A quantidade é obrigatória")
        @Min(value = 0, message = "Quantidade inválida")
        Integer quantidade
) {}