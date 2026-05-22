package br.com.cofrinh0.usuario;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class EmailDuplicadoException extends RuntimeException {

    public EmailDuplicadoException(final String mensagem) {
        super(mensagem);
    }
}
