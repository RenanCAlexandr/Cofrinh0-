package br.com.cofrinh0.movimentacao;

import br.com.cofrinh0.autenticacao.UsuarioAutenticadoUtil;
import br.com.cofrinh0.categoria.Categoria;
import br.com.cofrinh0.categoria.CategoriaRepository;
import br.com.cofrinh0.comum.excecao.NegocioException;
import br.com.cofrinh0.comum.excecao.RecursoNaoEncontradoException;
import br.com.cofrinh0.conta.ContaFinanceira;
import br.com.cofrinh0.conta.ContaFinanceiraRepository;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiro;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiroService;
import br.com.cofrinh0.usuario.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ContaFinanceiraRepository contaFinanceiraRepository;
    private final EspacoFinanceiroService espacoFinanceiroService;
    private final UsuarioAutenticadoUtil usuarioAutenticadoUtil;

    public MovimentacaoService(final MovimentacaoRepository movimentacaoRepository,
                               final CategoriaRepository categoriaRepository,
                               final ContaFinanceiraRepository contaFinanceiraRepository,
                               final EspacoFinanceiroService espacoFinanceiroService,
                               final UsuarioAutenticadoUtil usuarioAutenticadoUtil) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.categoriaRepository = categoriaRepository;
        this.contaFinanceiraRepository = contaFinanceiraRepository;
        this.espacoFinanceiroService = espacoFinanceiroService;
        this.usuarioAutenticadoUtil = usuarioAutenticadoUtil;
    }

    @Transactional
    public Movimentacao criar(final Long espacoId, final MovimentacaoRepresentation.Criar representation) {
        final EspacoFinanceiro espaco = espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        final Usuario responsavel = usuarioAutenticadoUtil.getUsuarioAutenticado();

        final Categoria categoria = categoriaRepository.findById(representation.getCategoriaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));

        // ← NOVO: Validar conta financeira (obrigatória)
        if (representation.getContaFinanceiraId() == null) {
            throw new NegocioException("Conta financeira é obrigatória");
        }

        final ContaFinanceira conta = contaFinanceiraRepository.findById(representation.getContaFinanceiraId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Conta financeira não encontrada"));

        // ← NOVO: Validar se conta pertence ao mesmo espaço
        if (!conta.getEspacoFinanceiro().getId().equals(espacoId)) {
            throw new NegocioException("Conta financeira não pertence ao espaço informado");
        }

        final Movimentacao movimentacao = Movimentacao.builder()
                .espacoFinanceiro(espaco)
                .categoria(categoria)
                .responsavel(responsavel)
                .contaFinanceira(conta)  // ← NOVO
                .valor(representation.getValor())
                .tipo(representation.getTipo())
                .dtMovimentacao(representation.getDtMovimentacao())
                .descricao(representation.getDescricao())
                .build();

        return movimentacaoRepository.save(movimentacao);
    }

    @Transactional(readOnly = true)
    public Page<Movimentacao> listar(final Long espacoId, final Pageable pageable) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        return movimentacaoRepository.findByEspacoFinanceiroOrderByDtMovimentacaoDescTipoDescricao(espacoId, pageable);
    }

    @Transactional(readOnly = true)
    public Page<Movimentacao> buscarComFiltros(final Long espacoId,
                                               final MovimentacaoRepresentation.Filtro filtro,
                                               final Pageable pageable) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        return movimentacaoRepository.buscarComFiltros(
                espacoId,
                filtro.getDtInicio(),
                filtro.getDtFim(),
                filtro.getCategoriaId(),
                filtro.getResponsavelId(),
                filtro.getTipo(),
                filtro.getValorMinimo(),
                filtro.getValorMaximo(),
                pageable);
    }

    @Transactional
    public Movimentacao editar(final Long espacoId, final Long movimentacaoId,
                               final MovimentacaoRepresentation.Criar representation) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        final Movimentacao movimentacao = movimentacaoRepository.findById(movimentacaoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Movimentação não encontrada"));

        validarMovimentacaoPertenceAoEspaco(movimentacao, espacoId);

        final Categoria categoria = categoriaRepository.findById(representation.getCategoriaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));

        movimentacao.setCategoria(categoria);
        movimentacao.setValor(representation.getValor());
        movimentacao.setTipo(representation.getTipo());
        movimentacao.setDtMovimentacao(representation.getDtMovimentacao());
        movimentacao.setDescricao(representation.getDescricao());

        return movimentacaoRepository.save(movimentacao);
    }

    @Transactional
    public void excluir(final Long espacoId, final Long movimentacaoId) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        final Movimentacao movimentacao = movimentacaoRepository.findById(movimentacaoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Movimentação não encontrada"));

        validarMovimentacaoPertenceAoEspaco(movimentacao, espacoId);

        movimentacaoRepository.delete(movimentacao);
    }

    private void validarMovimentacaoPertenceAoEspaco(final Movimentacao movimentacao, final Long espacoId) {
        if (!movimentacao.getEspacoFinanceiro().getId().equals(espacoId)) {
            throw new NegocioException("Movimentação não pertence ao espaço financeiro informado");
        }
    }
}
