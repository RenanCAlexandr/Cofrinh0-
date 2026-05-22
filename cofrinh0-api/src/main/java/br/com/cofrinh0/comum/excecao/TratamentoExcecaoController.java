package br.com.cofrinh0.comum.excecao;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class TratamentoExcecaoController {

    @ExceptionHandler(NegocioException.class)
    public ResponseEntity<Map<String, Object>> tratarNegocioException(final NegocioException ex) {
        final Map<String, Object> corpo = criarCorpoErro(HttpStatus.BAD_REQUEST, ex.getMessage());
        return ResponseEntity.badRequest().body(corpo);
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> tratarRecursoNaoEncontrado(final RecursoNaoEncontradoException ex) {
        final Map<String, Object> corpo = criarCorpoErro(HttpStatus.NOT_FOUND, ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(corpo);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> tratarValidacao(final MethodArgumentNotValidException ex) {
        final String mensagens = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        final Map<String, Object> corpo = criarCorpoErro(HttpStatus.BAD_REQUEST, mensagens);
        return ResponseEntity.badRequest().body(corpo);
    }

    private Map<String, Object> criarCorpoErro(final HttpStatus status, final String mensagem) {
        final Map<String, Object> corpo = new HashMap<>();
        corpo.put("timestamp", LocalDateTime.now().toString());
        corpo.put("status", status.value());
        corpo.put("erro", status.getReasonPhrase());
        corpo.put("mensagem", mensagem);
        return corpo;
    }
}
