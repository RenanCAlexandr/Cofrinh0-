package br.com.cofrinh0.cofrinho;

import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiroService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Collectors;

/**
 * CofrinhoController
 * 
 * Endpoints REST para gerenciar Cofrinhos (metas financeiras informativas).
 * 
 * Endpoints:
 * - POST   /api/espacos/{espacoId}/cofrinhos                 → Criar novo cofrinho
 * - GET    /api/espacos/{espacoId}/cofrinhos                 → Listar cofrinhos do espaço
 * - GET    /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}    → Obter detalhes de um cofrinho
 * - PUT    /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}    → Editar cofrinho
 * - DELETE /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}    → Desativar cofrinho (soft delete)
 * 
 * Validações:
 * - RN011: valor alvo > 0
 * - RN012: data prevista não pode ser no passado
 * - RN015: saldo atual calculado como SUM(aportes.valor)
 * - RN016: percentual progresso = (saldo / alvo) * 100, status = ALCANCADO se 100%
 */
@RestController
@RequestMapping("/api/espacos/{espacoId}/cofrinhos")
public class CofrinhoController {

    private final CofrinhoService cofrinhoService;
    private final EspacoFinanceiroService espacoFinanceiroService;

    public CofrinhoController(final CofrinhoService cofrinhoService,
                             final EspacoFinanceiroService espacoFinanceiroService) {
        this.cofrinhoService = cofrinhoService;
        this.espacoFinanceiroService = espacoFinanceiroService;
    }

    /**
     * POST /api/espacos/{espacoId}/cofrinhos
     * Criar novo cofrinho
     * 
     * Request body: CofrinhoRepresentation.Criar
     * Response: CofrinhoRepresentation.Listar (201 Created)
     */
    @PostMapping
    public ResponseEntity<CofrinhoRepresentation.Listar> criar(
            @PathVariable final Long espacoId,
            @Valid @RequestBody final CofrinhoRepresentation.Criar representation) {

        // Validar que o espaço existe
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        // Criar cofrinho
        final Cofrinho cofrinho = cofrinhoService.criar(
                espacoId,
                representation.getNome(),
                representation.getValorAlvo(),
                representation.getDataPrevista()
        );

        // Converter para representation
        final CofrinhoRepresentation.Listar resposta = converterParaListar(cofrinho);

        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    /**
     * GET /api/espacos/{espacoId}/cofrinhos
     * Listar cofrinhos ativos do espaço
     * 
     * Response: List<CofrinhoRepresentation.Listar>
     */
    @GetMapping
    public ResponseEntity<List<CofrinhoRepresentation.Listar>> listar(
            @PathVariable final Long espacoId) {

        // Validar que o espaço existe
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        // Listar cofrinhos
        final List<Cofrinho> cofrinhos = cofrinhoService.listar(espacoId);

        // Converter para representation
        final List<CofrinhoRepresentation.Listar> resposta = cofrinhos.stream()
                .map(this::converterParaListar)
                .collect(Collectors.toList());

        return ResponseEntity.ok(resposta);
    }

    /**
     * GET /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}
     * Obter detalhes de um cofrinho com aportes associados
     * 
     * Response: CofrinhoRepresentation.Listar
     */
    @GetMapping("/{cofrinhoId}")
    public ResponseEntity<CofrinhoRepresentation.Listar> obter(
            @PathVariable final Long espacoId,
            @PathVariable final Long cofrinhoId) {

        // Obter com detalhes (valida ownership)
        final Cofrinho cofrinho = cofrinhoService.obterComDetalhes(espacoId, cofrinhoId);

        // Converter para representation
        final CofrinhoRepresentation.Listar resposta = converterParaListar(cofrinho);

        return ResponseEntity.ok(resposta);
    }

    /**
     * PUT /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}
     * Editar cofrinho (apenas campos fornecidos são atualizados)
     * 
     * Request body: CofrinhoRepresentation.Editar
     * Response: CofrinhoRepresentation.Listar
     */
    @PutMapping("/{cofrinhoId}")
    public ResponseEntity<CofrinhoRepresentation.Listar> editar(
            @PathVariable final Long espacoId,
            @PathVariable final Long cofrinhoId,
            @Valid @RequestBody final CofrinhoRepresentation.Editar representation) {

        // Editar cofrinho
        final Cofrinho cofrinho = cofrinhoService.editar(
                espacoId,
                cofrinhoId,
                representation.getNome(),
                representation.getValorAlvo(),
                representation.getDataPrevista()
        );

        // Converter para representation
        final CofrinhoRepresentation.Listar resposta = converterParaListar(cofrinho);

        return ResponseEntity.ok(resposta);
    }

    /**
     * DELETE /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}
     * Desativar cofrinho (soft delete: ativo = false)
     * 
     * Response: 204 No Content
     */
    @DeleteMapping("/{cofrinhoId}")
    public ResponseEntity<Void> desativar(
            @PathVariable final Long espacoId,
            @PathVariable final Long cofrinhoId) {

        // Desativar cofrinho
        cofrinhoService.desativar(espacoId, cofrinhoId);

        return ResponseEntity.noContent().build();
    }

    /**
     * Converter Cofrinho para CofrinhoRepresentation.Listar
     */
    private CofrinhoRepresentation.Listar converterParaListar(final Cofrinho cofrinho) {
        final CofrinhoRepresentation.Listar dto = new CofrinhoRepresentation.Listar();
        dto.setId(cofrinho.getId());
        dto.setNome(cofrinho.getNome());
        dto.setDescricao(cofrinho.getDescricao());
        dto.setValorAlvo(cofrinho.getValorAlvo());
        dto.setDataPrevista(cofrinho.getDataPrevista());
        dto.setStatus(cofrinho.getStatus().name());
        dto.setSaldoAtual(cofrinho.getSaldoAtual());
        dto.setPercentualProgresso(cofrinho.getPercentualProgresso());
        // Converter LocalDateTime para LocalDate para JSON
        if (cofrinho.getDtCriacao() != null) {
            dto.setDtCriacao(cofrinho.getDtCriacao().toLocalDate());
        }
        return dto;
    }
}
