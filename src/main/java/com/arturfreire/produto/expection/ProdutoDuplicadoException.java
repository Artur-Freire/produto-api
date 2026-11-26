package com.arturfreire.produto.expection;

public class ProdutoDuplicadoException extends RuntimeException {
    public ProdutoDuplicadoException(String mensagem) {
        super(mensagem);
    }
}
