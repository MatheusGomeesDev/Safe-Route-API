package com.saferoute.api.exception;

public class NaoAutorizadoException extends ApiException {

    public NaoAutorizadoException(String mensagem) {
        super(mensagem);
    }

    public NaoAutorizadoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
