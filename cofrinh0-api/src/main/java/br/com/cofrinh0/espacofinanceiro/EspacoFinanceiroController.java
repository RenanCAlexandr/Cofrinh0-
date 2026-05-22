package br.com.cofrinh0.espacofinanceiro;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/espacos-financeiros")
public class EspacoFinanceiroController {

    private final EspacoFinanceiroService espacoFinanceiroService;

    public EspacoFinanceiroController(final EspacoFinanceiroService espacoFinanceiroService) {
        this.espacoFinanceiroService = espacoFinanceiroService;
    }

    @PostMapping
    public ResponseEntity<EspacoFinanceiroRepresentation> criar(
            @Valid @RequestBody final CriarEspacoFinanceiroRepresentation representation) {
        final EspacoFinanceiro espaco = espacoFinanceiroService.criar(representation);
        final EspacoFinanceiroRepresentation response = new EspacoFinanceiroRepresentation(
                espaco, Collections.emptyList());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<EspacoFinanceiroRepresentation>> listar() {
        final List<EspacoFinanceiroRepresentation> espacos = espacoFinanceiroService.listarEspacosDoUsuario();
        return ResponseEntity.ok(espacos);
    }
}
