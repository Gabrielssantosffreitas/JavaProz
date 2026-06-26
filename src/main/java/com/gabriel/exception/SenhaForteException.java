package com.gabriel.exception;

public class SenhaForteException extends RuntimeException {
    public SenhaForteException() {
        super("Senha fraca");
    }
}
