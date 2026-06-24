package br.com.cofrinh0.conta;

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

/**
 * Controller REST para Conta Financeira
 * 
 * Endpoints:
 * POST   /api/espacos-financeiros/{espacoId}/contas           - Criar conta
 * GET    /api/espacos-financeiros/{espacoId}/contas           - Listar contas ativas
 * GET    /api/espacos-financeiros/{espacoId}/contas/{contaId} - Obter conta
 * PUT    /api/espacos-financeiros/{espacoId}/contas/{contaId} - Editar conta
 * DELETE /api/espacos-financeiros/{espacoId}/contas/{contaId} - Desativar conta
 */
@RestController
@RequestMapping("/api/espacos-financeiros/{espacoId}/contas")
public class ContaFinanceiraController {

    private final ContaFinanceiraService contaService;

    public ContaFinanceiraController(final ContaFinanceiraService contaService) {
        this.contaService = contaService;
    }

    /**
     * Cria uma nova conta financeira
     */
    @PostMapping
    public ResponseEntity<ContaFinanceiraRepresentation> criar(
            @PathVariable final Long espacoId,
            @Valid @RequestBody final ContaFinanceiraRepresentation.Criar representation) {
        
        final ContaFinanceira conta = contaService.criar(
                espacoId,
                representation.getNome(),
                TipoContaFinanceira.valueOf(representation.getTipo()),
                representation.getSaldoInicial());
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ContaFinanceiraRepresentation(conta));
    }

    /**
     * Lista todas as contas ativas de um espaço financeiro
     */
    @GetMapping
    public ResponseEntity<List<ContaFinanceiraRepresentation>> listar(
            @PathVariable final Long espacoId) {
        
        final List<ContaFinanceiraRepresentation> contas = contaService.listarAtivasPorEspaco(espacoId)
                .stream()
                .map(ContaFinanceiraRepresentation::new)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(contas);
    }

    /**
     * Obtém uma conta específica
     */
    @GetMapping("/{contaId}")
    public ResponseEntity<ContaFinanceiraRepresentation> obter(
            @PathVariable final Long espacoId,
            @PathVariable final Long contaId) {
        
        final ContaFinanceira conta = contaService.obterPorId(contaId);
        
        // Validar que a conta pertence ao espaço
        if (!conta.getEspacoFinanceiro().getId().equals(espacoId)) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(new ContaFinanceiraRepresentation(conta));
    }

    /**
     * Edita uma conta existente
     */
    @PutMapping("/{contaId}")
    public ResponseEntity<ContaFinanceiraRepresentation> editar(
            @PathVariable final Long espacoId,
            @PathVariable final Long contaId,
            @Valid @RequestBody final ContaFinanceiraRepresentation.Editar representation) {
        
        final ContaFinanceira conta = contaService.obterPorId(contaId);
        
        // Validar que a conta pertence ao espaço
        if (!conta.getEspacoFinanceiro().getId().equals(espacoId)) {
            return ResponseEntity.notFound().build();
        }
        
        final ContaFinanceira atualizada = contaService.editar(
                contaId,
                representation.getNome(),
                TipoContaFinanceira.valueOf(representation.getTipo()),
                representation.getSaldoInicial());
        
        return ResponseEntity.ok(new ContaFinanceiraRepresentation(atualizada));
    }

    /**
     * Desativa uma conta
     */
    @DeleteMapping("/{contaId}")
    public ResponseEntity<Void> desativar(
            @PathVariable final Long espacoId,
            @PathVariable final Long contaId) {
        
        final ContaFinanceira conta = contaService.obterPorId(contaId);
        
        // Validar que a conta pertence ao espaço
        if (!conta.getEspacoFinanceiro().getId().equals(espacoId)) {
            return ResponseEntity.notFound().build();
        }
        
        contaService.desativar(contaId);
        return ResponseEntity.noContent().build();
    }
}
