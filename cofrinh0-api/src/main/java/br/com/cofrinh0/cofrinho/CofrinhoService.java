package br.com.cofrinh0.cofrinho;

import br.com.cofrinh0.aporte.AporteRepository;
import br.com.cofrinh0.comum.excecao.NegocioException;
import br.com.cofrinh0.comum.excecao.RecursoNaoEncontradoException;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiro;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiroRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Service: Cofrinho
 * 
 * Lógica de negócio para gerenciamento de cofrinhos (metas informativas).
 * 
 * Responsabilidades:
 * - CRUD de cofrinhos
 * - Cálculo de saldo (derivado dos aportes)
 * - Cálculo de percentual de progresso
 * - Validações de negócio (RN011, RN012, RN016)
 */
@Service
public class CofrinhoService {

    private final CofrinhoRepository cofrinhoRepository;
    private final EspacoFinanceiroRepository espacoRepository;
    private final AporteRepository aporteRepository;

    public CofrinhoService(final CofrinhoRepository cofrinhoRepository,
                           final EspacoFinanceiroRepository espacoRepository,
                           final AporteRepository aporteRepository) {
        this.cofrinhoRepository = cofrinhoRepository;
        this.espacoRepository = espacoRepository;
        this.aporteRepository = aporteRepository;
    }

    /**
     * Cria um novo cofrinho
     * 
     * Validações:
     * - RN011: valorAlvo > 0
     * - RN012: dataPrevista não pode ser no passado
     */
    @Transactional
    public Cofrinho criar(final Long espacoId,
                          final String nome,
                          final BigDecimal valorAlvo,
                          final LocalDate dataPrevista) {
        
        // Validar espaço
        final EspacoFinanceiro espaco = espacoRepository.findById(espacoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Espaço financeiro não encontrado"));

        // RN011: valorAlvo > 0
        if (valorAlvo == null || valorAlvo.compareTo(BigDecimal.ZERO) <= 0) {
            throw new NegocioException("Valor alvo deve ser maior que zero");
        }

        // RN012: dataPrevista não pode ser no passado
        if (dataPrevista != null && dataPrevista.isBefore(LocalDate.now())) {
            throw new NegocioException("Data prevista não pode ser no passado");
        }

        final Cofrinho cofrinho = Cofrinho.builder()
                .espacoFinanceiro(espaco)
                .nome(nome)
                .valorAlvo(valorAlvo)
                .dataPrevista(dataPrevista)
                .status(StatusCofrinho.ATIVO)
                .ativo(true)
                .build();

        return cofrinhoRepository.save(cofrinho);
    }

    /**
     * Lista todos os cofrinhos ativos de um espaço com cálculo de saldo
     * 
     * O saldo é calculado via SUM(aportes.valor) e populado em @Transient
     */
    @Transactional(readOnly = true)
    public List<Cofrinho> listar(final Long espacoId) {
        final List<Cofrinho> cofrinhos = cofrinhoRepository.findAtivosByEspacoFinanceiroIdOrdenado(espacoId);
        
        // Calcular saldo e percentual para cada cofrinho
        cofrinhos.forEach(this::calcularCamposDerivados);
        
        return cofrinhos;
    }

    /**
     * Lista cofrinhos com paginação
     */
    @Transactional(readOnly = true)
    public Page<Cofrinho> listarPaginado(final Long espacoId, final Pageable pageable) {
        final Page<Cofrinho> page = cofrinhoRepository.findAllByEspacoFinanceiroId(espacoId, pageable);
        
        // Calcular saldo e percentual para cada cofrinho
        page.forEach(this::calcularCamposDerivados);
        
        return page;
    }

    /**
     * Obtém um cofrinho com todos os detalhes (incluindo saldo calculado)
     */
    @Transactional(readOnly = true)
    public Cofrinho obterComDetalhes(final Long espacoId, final Long cofrinhoId) {
        // Validar que cofrinho pertence ao espaço
        if (!cofrinhoRepository.existsAtivoByIdAndEspacoId(cofrinhoId, espacoId)) {
            throw new RecursoNaoEncontradoException("Cofrinho não encontrado");
        }

        final Cofrinho cofrinho = cofrinhoRepository.findAtivoById(cofrinhoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cofrinho não encontrado"));

        // Calcular saldo e percentual
        calcularCamposDerivados(cofrinho);

        return cofrinho;
    }

    /**
     * Edita um cofrinho existente
     */
    @Transactional
    public Cofrinho editar(final Long espacoId,
                           final Long cofrinhoId,
                           final String nome,
                           final BigDecimal valorAlvo,
                           final LocalDate dataPrevista) {
        
        final Cofrinho cofrinho = obterComDetalhes(espacoId, cofrinhoId);

        if (nome != null && !nome.isEmpty()) {
            cofrinho.setNome(nome);
        }

        if (valorAlvo != null) {
            // RN011: valorAlvo > 0
            if (valorAlvo.compareTo(BigDecimal.ZERO) <= 0) {
                throw new NegocioException("Valor alvo deve ser maior que zero");
            }
            cofrinho.setValorAlvo(valorAlvo);
        }

        if (dataPrevista != null) {
            // RN012: dataPrevista não pode ser no passado
            if (dataPrevista.isBefore(LocalDate.now())) {
                throw new NegocioException("Data prevista não pode ser no passado");
            }
            cofrinho.setDataPrevista(dataPrevista);
        }

        return cofrinhoRepository.save(cofrinho);
    }

    /**
     * Desativa um cofrinho (soft delete)
     */
    @Transactional
    public void desativar(final Long espacoId, final Long cofrinhoId) {
        final Cofrinho cofrinho = obterComDetalhes(espacoId, cofrinhoId);
        cofrinho.setAtivo(false);
        cofrinhoRepository.save(cofrinho);
    }

    /**
     * Calcula saldo e percentual de progresso (campos derivados @Transient)
     * 
     * RN015: Saldo derivado = SUM(aportes.valor)
     * RN016: Status = ALCANCADO quando saldo >= meta
     */
    private void calcularCamposDerivados(final Cofrinho cofrinho) {
        // RN015: Calcular saldo como soma dos aportes
        final BigDecimal saldoAtual = aporteRepository.sumValorByCofrinhoId(cofrinho.getId());
        cofrinho.setSaldoAtual(saldoAtual);

        // Calcular percentual de progresso
        if (cofrinho.getValorAlvo() != null && cofrinho.getValorAlvo().compareTo(BigDecimal.ZERO) > 0) {
            final Double percentual = saldoAtual.divide(cofrinho.getValorAlvo())
                    .multiply(new BigDecimal(100))
                    .doubleValue();
            cofrinho.setPercentualProgresso(percentual);

            // RN016: Status = ALCANCADO quando saldo >= meta (calculado, não setado)
            if (saldoAtual.compareTo(cofrinho.getValorAlvo()) >= 0) {
                cofrinho.setStatus(StatusCofrinho.ALCANCADO);
            }
        } else {
            cofrinho.setPercentualProgresso(0.0);
        }
    }

    /**
     * Obtém quantidade de aportes de um cofrinho
     */
    @Transactional(readOnly = true)
    public Long contarAportes(final Long cofrinhoId) {
        return aporteRepository.countByCofrinhoId(cofrinhoId);
    }

    /**
     * Calcula saldo de um cofrinho (utilizado por AporteService)
     */
    @Transactional(readOnly = true)
    public BigDecimal calcularSaldo(final Long cofrinhoId) {
        return aporteRepository.sumValorByCofrinhoId(cofrinhoId);
    }
}
