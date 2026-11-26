package com.arturfreire.produto.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

import static com.arturfreire.produto.util.Constantes.E_OBRIGATORIO;
import static com.arturfreire.produto.util.Constantes.QUANTIDADE_INVALIDA;

public record ProdutoRequestDTO(
        @NotBlank(message = E_OBRIGATORIO)
        String nome,
        @NotBlank(message = E_OBRIGATORIO)
        String marca,

        @NotBlank(message = E_OBRIGATORIO)
        String modelo,


        @NotNull(message = E_OBRIGATORIO)
        @Min(value = 0, message = QUANTIDADE_INVALIDA)
        BigDecimal preco,

        @NotNull(message = E_OBRIGATORIO)
        @Min(value = 0, message = QUANTIDADE_INVALIDA)
        Integer quantidade

){}