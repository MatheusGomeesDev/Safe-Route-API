package com.saferoute.api.exception;

public abstract class ApiException extends RuntimeException {

    protected ApiException(String mensagem) {
        super(mensagem);
    }

    protected ApiException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
