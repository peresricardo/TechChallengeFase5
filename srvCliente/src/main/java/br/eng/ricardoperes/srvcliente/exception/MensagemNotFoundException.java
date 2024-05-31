package br.eng.ricardoperes.srvcliente.exception;

public class MensagemNotFoundException extends RuntimeException {
    public MensagemNotFoundException(String ex) {
        super(ex);
    }
}