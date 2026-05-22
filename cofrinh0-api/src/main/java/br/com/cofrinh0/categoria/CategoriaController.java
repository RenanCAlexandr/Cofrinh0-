package br.com.cofrinh0.categoria;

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
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/espacos-financeiros/{espacoId}/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(final CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity<CategoriaRepresentation> criar(
            @PathVariable final Long espacoId,
            @Valid @RequestBody final CategoriaRepresentation.Criar representation) {
        final Categoria categoria = categoriaService.criar(espacoId, representation);
        return ResponseEntity.status(HttpStatus.CREATED).body(new CategoriaRepresentation(categoria));
    }

    @PutMapping("/{categoriaId}")
    public ResponseEntity<CategoriaRepresentation> editar(
            @PathVariable final Long espacoId,
            @PathVariable final Long categoriaId,
            @Valid @RequestBody final CategoriaRepresentation.Editar representation) {
        final Categoria categoria = categoriaService.editar(espacoId, categoriaId, representation);
        return ResponseEntity.ok(new CategoriaRepresentation(categoria));
    }

    @DeleteMapping("/{categoriaId}")
    public ResponseEntity<Void> desativar(
            @PathVariable final Long espacoId,
            @PathVariable final Long categoriaId) {
        categoriaService.desativar(espacoId, categoriaId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<CategoriaRepresentation>> listar(@PathVariable final Long espacoId) {
        final List<CategoriaRepresentation> categorias = categoriaService.listar(espacoId).stream()
                .map(CategoriaRepresentation::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(categorias);
    }
}
