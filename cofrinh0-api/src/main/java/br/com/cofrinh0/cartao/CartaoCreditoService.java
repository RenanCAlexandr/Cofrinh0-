package br.com.cofrinh0.cartao;

import br.com.cofrinh0.autenticacao.UsuarioAutenticadoUtil;
import br.com.cofrinh0.categoria.Categoria;
import br.com.cofrinh0.categoria.CategoriaRepository;
import br.com.cofrinh0.comum.excecao.NegocioException;
import br.com.cofrinh0.comum.excecao.RecursoNaoEncontradoException;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiro;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiroService;
import br.com.cofrinh0.usuario.Usuario;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CartaoCreditoService {

    private final CartaoCreditoRepository cartaoCreditoRepository;
    private final CompraCartaoRepository compraCartaoRepository;
    private final ParcelaRepository parcelaRepository;
    private final CategoriaRepository categoriaRepository;
    private final EspacoFinanceiroService espacoFinanceiroService;
    private final UsuarioAutenticadoUtil usuarioAutenticadoUtil;

    public CartaoCreditoService(final CartaoCreditoRepository cartaoCreditoRepository,
                                final CompraCartaoRepository compraCartaoRepository,
                                final ParcelaRepository parcelaRepository,
                                final CategoriaRepository categoriaRepository,
                                final EspacoFinanceiroService espacoFinanceiroService,
                                final UsuarioAutenticadoUtil usuarioAutenticadoUtil) {
        this.cartaoCreditoRepository = cartaoCreditoRepository;
        this.compraCartaoRepository = compraCartaoRepository;
        this.parcelaRepository = parcelaRepository;
        this.categoriaRepository = categoriaRepository;
        this.espacoFinanceiroService = espacoFinanceiroService;
        this.usuarioAutenticadoUtil = usuarioAutenticadoUtil;
    }

    @Transactional
    public CartaoCredito criarCartao(final Long espacoId, final CartaoCreditoRepresentation.Criar representation) {
        final EspacoFinanceiro espaco = espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        final CartaoCredito cartao = CartaoCredito.builder()
                .espacoFinanceiro(espaco)
                .nome(representation.getNome())
                .limite(representation.getLimite())
                .diaVencimento(representation.getDiaVencimento())
                .diaFechamento(representation.getDiaFechamento())
                .build();

        return cartaoCreditoRepository.save(cartao);
    }

    @Transactional(readOnly = true)
    public List<CartaoCredito> listarCartoes(final Long espacoId) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        return cartaoCreditoRepository.findByEspacoFinanceiroId(espacoId);
    }

    @Transactional
    public CartaoCredito editarCartao(final Long espacoId, final Long cartaoId,
                                      final CartaoCreditoRepresentation.Criar representation) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        final CartaoCredito cartao = buscarCartao(cartaoId);
        validarCartaoPertenceAoEspaco(cartao, espacoId);

        cartao.setNome(representation.getNome());
        cartao.setLimite(representation.getLimite());
        cartao.setDiaVencimento(representation.getDiaVencimento());
        cartao.setDiaFechamento(representation.getDiaFechamento());
        cartao.setBandeira(representation.getBandeira());
        cartao.setAtivo(representation.getAtivo() != null ? representation.getAtivo() : true);

        return cartaoCreditoRepository.save(cartao);
    }

    @Transactional
    public void excluirCartao(final Long espacoId, final Long cartaoId) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        final CartaoCredito cartao = buscarCartao(cartaoId);
        validarCartaoPertenceAoEspaco(cartao, espacoId);

        // Validar se existem compras/parcelas lançadas
        final List<CompraCartao> compras = compraCartaoRepository.findByCartaoCreditoId(cartaoId);
        if (!compras.isEmpty()) {
            throw new NegocioException("Não é possível excluir um cartão que possui compras e parcelas lançadas. Remova as compras antes de excluir o cartão.");
        }

        cartaoCreditoRepository.delete(cartao);
    }

    @Transactional
    public CompraCartao registrarCompra(final Long espacoId,
                                        final Long cartaoId,
                                        final CartaoCreditoRepresentation.CriarCompra representation) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        final CartaoCredito cartao = buscarCartao(cartaoId);
        validarCartaoPertenceAoEspaco(cartao, espacoId);
        final Usuario responsavel = usuarioAutenticadoUtil.getUsuarioAutenticado();

        final Categoria categoria = categoriaRepository.findById(representation.getCategoriaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));

        final CompraCartao compra = CompraCartao.builder()
                .cartaoCredito(cartao)
                .categoria(categoria)
                .responsavel(responsavel)
                .valorTotal(representation.getValor())
                .quantidadeParcelas(representation.getQuantidadeParcelas())
                .descricao(representation.getDescricao())
                .dtCompra(representation.getDtCompra())
                .build();

        final CompraCartao compraSalva = compraCartaoRepository.save(compra);
        gerarParcelas(compraSalva, cartao);

        return compraSalva;
    }

    @Transactional
    public void excluirCompra(final Long espacoId, final Long cartaoId, final Long compraId) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        final CartaoCredito cartao = buscarCartao(cartaoId);
        validarCartaoPertenceAoEspaco(cartao, espacoId);

        final CompraCartao compra = compraCartaoRepository.findById(compraId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Compra não encontrada"));

        if (!compra.getCartaoCredito().getId().equals(cartaoId)) {
            throw new NegocioException("Compra não pertence ao cartão informado");
        }

        // Excluir parcelas associadas
        parcelaRepository.deleteByCompraCartaoId(compraId);

        // Excluir compra
        compraCartaoRepository.delete(compra);
    }

    @Transactional(readOnly = true)
    public CartaoCreditoRepresentation.FaturaRepresentation buscarFatura(final Long espacoId,
                                                                         final Long cartaoId,
                                                                         final int mes,
                                                                         final int ano) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        final CartaoCredito cartao = buscarCartao(cartaoId);
        validarCartaoPertenceAoEspaco(cartao, espacoId);

        final LocalDate dtFechamento = calcularDataFechamento(cartao, mes, ano);
        final LocalDate dtFechamentoAnterior = dtFechamento.minusMonths(1);
        final LocalDate dtVencimento = LocalDate.of(ano, mes, Math.min(cartao.getDiaVencimento(), LocalDate.of(ano, mes, 1).lengthOfMonth()));

        final List<Parcela> parcelas = parcelaRepository.buscarParcelasPorCartaoEPeriodo(
                cartaoId, dtFechamentoAnterior.plusDays(1), dtFechamento);

        final BigDecimal valorTotal = parcelaRepository.somarParcelasPorCartaoEPeriodo(
                cartaoId, dtFechamentoAnterior.plusDays(1), dtFechamento);

        return new CartaoCreditoRepresentation.FaturaRepresentation(cartao, valorTotal, dtVencimento, parcelas);
    }

    private void gerarParcelas(final CompraCartao compra, final CartaoCredito cartao) {
        final BigDecimal valorParcela = compra.getValorTotal()
                .divide(BigDecimal.valueOf(compra.getQuantidadeParcelas()), 2, RoundingMode.HALF_UP);

        final List<Parcela> parcelas = new ArrayList<>();
        LocalDate dtVencimentoParcela = calcularPrimeiroVencimentoParcela(compra.getDtCompra(), cartao);

        for (int i = 1; i <= compra.getQuantidadeParcelas(); i++) {
            final Parcela parcela = Parcela.builder()
                    .compraCartao(compra)
                    .numeroParcela(i)
                    .valor(valorParcela)
                    .dtVencimento(dtVencimentoParcela)
                    .build();
            parcelas.add(parcela);
            dtVencimentoParcela = dtVencimentoParcela.plusMonths(1);
        }

        parcelaRepository.saveAll(parcelas);
    }

    private LocalDate calcularPrimeiroVencimentoParcela(final LocalDate dtCompra, final CartaoCredito cartao) {
        final int diaFechamento = cartao.getDiaFechamento();
        final int diaVencimento = cartao.getDiaVencimento();

        LocalDate dataFechamentoAtual = LocalDate.of(dtCompra.getYear(), dtCompra.getMonthValue(),
                Math.min(diaFechamento, dtCompra.lengthOfMonth()));

        if (dtCompra.isAfter(dataFechamentoAtual)) {
            dataFechamentoAtual = dataFechamentoAtual.plusMonths(1);
        }

        final LocalDate mesVencimento = dataFechamentoAtual.plusMonths(1);
        return LocalDate.of(mesVencimento.getYear(), mesVencimento.getMonthValue(),
                Math.min(diaVencimento, mesVencimento.lengthOfMonth()));
    }

    private LocalDate calcularDataFechamento(final CartaoCredito cartao, final int mes, final int ano) {
        final int diaFechamento = cartao.getDiaFechamento();
        return LocalDate.of(ano, mes, Math.min(diaFechamento, LocalDate.of(ano, mes, 1).lengthOfMonth()));
    }

    private CartaoCredito buscarCartao(final Long cartaoId) {
        return cartaoCreditoRepository.findById(cartaoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cartão de crédito não encontrado"));
    }

    private void validarCartaoPertenceAoEspaco(final CartaoCredito cartao, final Long espacoId) {
        if (!cartao.getEspacoFinanceiro().getId().equals(espacoId)) {
            throw new NegocioException("Cartão de crédito não pertence ao espaço financeiro informado");
        }
    }
}
