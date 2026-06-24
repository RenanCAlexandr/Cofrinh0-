package br.com.cofrinh0.conta;

import br.com.cofrinh0.comum.excecao.RecursoNaoEncontradoException;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiro;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiroService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Serviço de negócio para Conta Financeira
 * 
 * Responsabilidades:
 * - CRUD de contas
 * - Validação de regras de negócio
 * - Cálculo de saldos (delegado para queries otimizadas)
 * - Gerenciamento de conta padrão
 */
@Service
@Transactional
public class ContaFinanceiraService {

    private final ContaFinanceiraRepository contaRepository;
    private final EspacoFinanceiroService espacoService;

    public ContaFinanceiraService(
            final ContaFinanceiraRepository contaRepository,
            final EspacoFinanceiroService espacoService) {
        this.contaRepository = contaRepository;
        this.espacoService = espacoService;
    }

    /**
     * Cria uma nova conta financeira
     */
    public ContaFinanceira criar(final Long espacoFinanceiroId,
                                 final String nome,
                                 final TipoContaFinanceira tipo,
                                 final BigDecimal saldoInicial) {
        final EspacoFinanceiro espaco = espacoService.buscarEspacoDoUsuario(espacoFinanceiroId);

        // Validar nome duplicado
        if (contaRepository.findByNomeAndEspacoFinanceiroId(espacoFinanceiroId, nome).isPresent()) {
            throw new IllegalArgumentException("Já existe conta ativa com nome: " + nome);
        }

        final ContaFinanceira conta = ContaFinanceira.builder()
                .espacoFinanceiro(espaco)
                .nome(nome)
                .tipo(tipo)
                .saldoInicial(saldoInicial)
                .build();

        return contaRepository.save(conta);
    }

    /**
     * Obtém uma conta pelo ID, lançando exceção se não encontrar
     */
    public ContaFinanceira obterPorId(final Long contaId) {
        return contaRepository.findById(contaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Conta não encontrada: " + contaId));
    }

    /**
     * Edita uma conta existente
     */
    public ContaFinanceira editar(final Long contaId,
                                  final String nome,
                                  final TipoContaFinanceira tipo,
                                  final BigDecimal saldoInicial) {
        final ContaFinanceira conta = obterPorId(contaId);

        // Validar nome duplicado (excluindo a própria conta)
        if (!conta.getNome().equals(nome) &&
            contaRepository.existeNomeDuplicado(conta.getEspacoFinanceiro().getId(), nome, contaId)) {
            throw new IllegalArgumentException("Já existe conta ativa com nome: " + nome);
        }

        conta.alterarNome(nome);
        conta.alterarTipo(tipo);
        conta.alterarSaldoInicial(saldoInicial);

        return contaRepository.save(conta);
    }

    /**
     * Lista todas as contas ativas de um espaço, ordenadas alfabeticamente
     */
    @Transactional(readOnly = true)
    public List<ContaFinanceira> listarAtivasPorEspaco(final Long espacoFinanceiroId) {
        espacoService.buscarEspacoDoUsuario(espacoFinanceiroId); // Validar espaço existe
        return contaRepository.findAtivasByEspacoFinanceiroIdOrdenado(espacoFinanceiroId);
    }

    /**
     * Lista todas as contas (ativas e inativas) de um espaço
     */
    @Transactional(readOnly = true)
    public List<ContaFinanceira> listarTodasPorEspaco(final Long espacoFinanceiroId) {
        espacoService.buscarEspacoDoUsuario(espacoFinanceiroId); // Validar espaço existe
        return contaRepository.findAllByEspacoFinanceiroIdOrdenado(espacoFinanceiroId);
    }

    /**
     * Desativa uma conta
     */
    public ContaFinanceira desativar(final Long contaId) {
        final ContaFinanceira conta = obterPorId(contaId);
        conta.desativar();
        return contaRepository.save(conta);
    }

    /**
     * Ativa uma conta
     */
    public ContaFinanceira ativar(final Long contaId) {
        final ContaFinanceira conta = obterPorId(contaId);
        conta.ativar();
        return contaRepository.save(conta);
    }

    /**
     * Calcula o saldo ATUAL de uma conta
     * 
     * Será executado em FASE 1 após Movimentacao ter relacionamento com ContaFinanceira
     * Por enquanto, retorna saldoInicial como placeholder
     */
    @Transactional(readOnly = true)
    public BigDecimal calcularSaldoAtual(final Long contaId) {
        final ContaFinanceira conta = obterPorId(contaId);
        
        try {
            // Em FASE 2: descomentar quando Movimentacao tiver FK para ContaFinanceira
            // return contaRepository.calcularSaldoAtual(contaId);
            
            // PLACEHOLDER: retorna apenas saldoInicial
            return conta.getSaldoInicial();
        } catch (final Exception e) {
            // Fallback: retorna saldoInicial
            return conta.getSaldoInicial();
        }
    }
}
