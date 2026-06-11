package br.com.cofrinh0.cartao;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/espacos-financeiros/{espacoId}/cartoes")
public class CartaoCreditoController {

    private final CartaoCreditoService cartaoCreditoService;

    public CartaoCreditoController(final CartaoCreditoService cartaoCreditoService) {
        this.cartaoCreditoService = cartaoCreditoService;
    }

    @PostMapping
    public ResponseEntity<CartaoCreditoRepresentation> criar(
            @PathVariable final Long espacoId,
            @Valid @RequestBody final CartaoCreditoRepresentation.Criar representation) {
        final CartaoCredito cartao = cartaoCreditoService.criarCartao(espacoId, representation);
        return ResponseEntity.status(HttpStatus.CREATED).body(new CartaoCreditoRepresentation(cartao));
    }

    @PutMapping("/{cartaoId}")
    public ResponseEntity<CartaoCreditoRepresentation> editar(
            @PathVariable final Long espacoId,
            @PathVariable final Long cartaoId,
            @Valid @RequestBody final CartaoCreditoRepresentation.Criar representation) {
        final CartaoCredito cartao = cartaoCreditoService.editarCartao(espacoId, cartaoId, representation);
        return ResponseEntity.ok(new CartaoCreditoRepresentation(cartao));
    }

    @DeleteMapping("/{cartaoId}")
    public ResponseEntity<Void> excluir(
            @PathVariable final Long espacoId,
            @PathVariable final Long cartaoId) {
        cartaoCreditoService.excluirCartao(espacoId, cartaoId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<CartaoCreditoRepresentation>> listar(@PathVariable final Long espacoId) {
        final List<CartaoCreditoRepresentation> cartoes = cartaoCreditoService.listarCartoes(espacoId).stream()
                .map(CartaoCreditoRepresentation::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(cartoes);
    }

    @PostMapping("/{cartaoId}/compras")
    public ResponseEntity<CartaoCreditoRepresentation.CompraRepresentation> registrarCompra(
            @PathVariable final Long espacoId,
            @PathVariable final Long cartaoId,
            @Valid @RequestBody final CartaoCreditoRepresentation.CriarCompra representation) {
        final CompraCartao compra = cartaoCreditoService.registrarCompra(espacoId, cartaoId, representation);
        return ResponseEntity.status(HttpStatus.CREATED).body(new CartaoCreditoRepresentation.CompraRepresentation(compra));
    }

    @DeleteMapping("/{cartaoId}/compras/{compraId}")
    public ResponseEntity<Void> excluirCompra(
            @PathVariable final Long espacoId,
            @PathVariable final Long cartaoId,
            @PathVariable final Long compraId) {
        cartaoCreditoService.excluirCompra(espacoId, cartaoId, compraId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{cartaoId}/faturas")
    public ResponseEntity<CartaoCreditoRepresentation.FaturaRepresentation> buscarFatura(
            @PathVariable final Long espacoId,
            @PathVariable final Long cartaoId,
            @RequestParam final int mes,
            @RequestParam final int ano) {
        final CartaoCreditoRepresentation.FaturaRepresentation fatura =
                cartaoCreditoService.buscarFatura(espacoId, cartaoId, mes, ano);
        return ResponseEntity.ok(fatura);
    }
}
