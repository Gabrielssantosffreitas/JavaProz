package com.gabriel.exception;

public class PessoaNaoEncontradaException extends RuntimeException {
    public PessoaNaoEncontradaException() {
        super("Pessoa Nao Encontrada");
    }
}
