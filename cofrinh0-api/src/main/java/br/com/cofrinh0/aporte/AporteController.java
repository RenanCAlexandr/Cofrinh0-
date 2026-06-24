package br.com.cofrinh0.aporte;

import br.com.cofrinh0.cofrinho.CofrinhoService;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * AporteController
 * 
 * Endpoints REST para gerenciar Aportes (depósitos em cofrinhos).
 * 
 * Endpoints:
 * - POST   /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}/aportes        → Criar novo aporte
 * - GET    /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}/aportes        → Listar aportes de um cofrinho
 * - DELETE /api/espacos/{espacoId}/aportes/{aporteId}                    → Excluir aporte (soft delete)
 * 
 * Validações:
 * - RN013: valor > 0
 * - RN014: data do aporte não pode ser no futuro
 * - Responsável é automaticamente o usuário autenticado
 * - Cofrinho deve pertencer ao espaço
 */
@RestController
@RequestMapping("/api/espacos/{espacoId}")
public class AporteController {

    private final AporteService aporteService;
    private final CofrinhoService cofrinhoService;
    private final EspacoFinanceiroService espacoFinanceiroService;

    public AporteController(final AporteService aporteService,
                           final CofrinhoService cofrinhoService,
                           final EspacoFinanceiroService espacoFinanceiroService) {
        this.aporteService = aporteService;
        this.cofrinhoService = cofrinhoService;
        this.espacoFinanceiroService = espacoFinanceiroService;
    }

    /**
     * POST /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}/aportes
     * Criar novo aporte para um cofrinho
     * 
     * Request body: AporteRepresentation.Criar
     * Response: AporteRepresentation.Listar (201 Created)
     */
    @PostMapping("/cofrinhos/{cofrinhoId}/aportes")
    public ResponseEntity<AporteRepresentation.Listar> criar(
            @PathVariable final Long espacoId,
            @PathVariable final Long cofrinhoId,
            @Valid @RequestBody final AporteRepresentation.Criar representation) {

        // Validar que o espaço existe
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        // Validar que o cofrinho pertence ao espaço
        cofrinhoService.obterComDetalhes(espacoId, cofrinhoId);

        // Criar aporte
        final Aporte aporte = aporteService.criar(
                espacoId,
                cofrinhoId,
                representation.getValor(),
                representation.getDataAporte(),
                representation.getDescricao()
        );

        // Converter para representation
        final AporteRepresentation.Listar resposta = converterParaListar(aporte);

        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    /**
     * GET /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}/aportes
     * Listar aportes de um cofrinho
     * 
     * Response: List<AporteRepresentation.Listar>
     */
    @GetMapping("/cofrinhos/{cofrinhoId}/aportes")
    public ResponseEntity<List<AporteRepresentation.Listar>> listarPorCofrinho(
            @PathVariable final Long espacoId,
            @PathVariable final Long cofrinhoId) {

        // Validar que o espaço existe
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        // Validar que o cofrinho pertence ao espaço
        cofrinhoService.obterComDetalhes(espacoId, cofrinhoId);

        // Listar aportes
        final List<Aporte> aportes = aporteService.listarPorCofrinho(espacoId, cofrinhoId);

        // Converter para representation
        final List<AporteRepresentation.Listar> resposta = aportes.stream()
                .map(this::converterParaListar)
                .collect(Collectors.toList());

        return ResponseEntity.ok(resposta);
    }

    /**
     * DELETE /api/espacos/{espacoId}/cofrinhos/{cofrinhoId}/aportes/{aporteId}
     * Excluir aporte (soft delete: ativo = false)
     * 
     * Response: 204 No Content
     */
    @DeleteMapping("/cofrinhos/{cofrinhoId}/aportes/{aporteId}")
    public ResponseEntity<Void> excluir(
            @PathVariable final Long espacoId,
            @PathVariable final Long cofrinhoId,
            @PathVariable final Long aporteId) {

        // Validar que o espaço existe
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        // Validar que o cofrinho pertence ao espaço
        cofrinhoService.obterComDetalhes(espacoId, cofrinhoId);

        // Excluir aporte
        aporteService.excluir(espacoId, cofrinhoId, aporteId);

        return ResponseEntity.noContent().build();
    }

    /**
     * Converter Aporte para AporteRepresentation.Listar
     */
    private AporteRepresentation.Listar converterParaListar(final Aporte aporte) {
        final AporteRepresentation.Listar dto = new AporteRepresentation.Listar();
        dto.setId(aporte.getId());
        dto.setValor(aporte.getValor());
        dto.setDataAporte(aporte.getDataAporte());
        if (aporte.getResponsavel() != null) {
            dto.setResponsavelNome(aporte.getResponsavel().getNome());
            dto.setResponsavelId(aporte.getResponsavel().getId());
        }
        dto.setDescricao(aporte.getDescricao());
        // Converter LocalDateTime para LocalDate para JSON
        if (aporte.getDtCriacao() != null) {
            dto.setDtCriacao(aporte.getDtCriacao().toLocalDate());
        }
        return dto;
    }
}
