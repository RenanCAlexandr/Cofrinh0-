package br.com.cofrinh0.movimentacao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/espacos-financeiros/{espacoId}/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    public MovimentacaoController(final MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    @PostMapping
    public ResponseEntity<MovimentacaoRepresentation> criar(
            @PathVariable final Long espacoId,
            @Valid @RequestBody final MovimentacaoRepresentation.Criar representation) {
        final Movimentacao movimentacao = movimentacaoService.criar(espacoId, representation);
        return ResponseEntity.status(HttpStatus.CREATED).body(new MovimentacaoRepresentation(movimentacao));
    }

    @PutMapping("/{movimentacaoId}")
    public ResponseEntity<MovimentacaoRepresentation> editar(
            @PathVariable final Long espacoId,
            @PathVariable final Long movimentacaoId,
            @Valid @RequestBody final MovimentacaoRepresentation.Criar representation) {
        final Movimentacao movimentacao = movimentacaoService.editar(espacoId, movimentacaoId, representation);
        return ResponseEntity.ok(new MovimentacaoRepresentation(movimentacao));
    }

    @DeleteMapping("/{movimentacaoId}")
    public ResponseEntity<Void> excluir(
            @PathVariable final Long espacoId,
            @PathVariable final Long movimentacaoId) {
        movimentacaoService.excluir(espacoId, movimentacaoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<MovimentacaoRepresentation>> listar(
            @PathVariable final Long espacoId,
            final Pageable pageable) {
        final Page<MovimentacaoRepresentation> pagina = movimentacaoService.listar(espacoId, pageable)
                .map(MovimentacaoRepresentation::new);
        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/filtrar")
    public ResponseEntity<Page<MovimentacaoRepresentation>> filtrar(
            @PathVariable final Long espacoId,
            final MovimentacaoRepresentation.Filtro filtro,
            final Pageable pageable) {
        final Page<MovimentacaoRepresentation> pagina = movimentacaoService
                .buscarComFiltros(espacoId, filtro, pageable)
                .map(MovimentacaoRepresentation::new);
        return ResponseEntity.ok(pagina);
    }
}
