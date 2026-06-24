package br.com.cofrinh0.conta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repositório para queries de Conta Financeira
 */
@Repository
public interface ContaFinanceiraRepository extends JpaRepository<ContaFinanceira, Long> {

    /**
     * Busca todas as contas ativas de um espaço financeiro, ordenadas alfabeticamente por nome
     */
    @Query("SELECT c FROM ContaFinanceira c " +
           "WHERE c.espacoFinanceiro.id = :espacoFinanceiroId " +
           "AND c.ativo = true " +
           "ORDER BY c.nome ASC")
    List<ContaFinanceira> findAtivasByEspacoFinanceiroIdOrdenado(@Param("espacoFinanceiroId") Long espacoFinanceiroId);

    /**
     * Busca todas as contas (ativas e inativas) de um espaço, ordenadas por nome
     */
    @Query("SELECT c FROM ContaFinanceira c " +
           "WHERE c.espacoFinanceiro.id = :espacoFinanceiroId " +
           "ORDER BY c.nome ASC")
    List<ContaFinanceira> findAllByEspacoFinanceiroIdOrdenado(@Param("espacoFinanceiroId") Long espacoFinanceiroId);

    /**
     * Busca uma conta ativa pelo nome e espaço financeiro
     */
    @Query("SELECT c FROM ContaFinanceira c " +
           "WHERE c.espacoFinanceiro.id = :espacoFinanceiroId " +
           "AND c.nome = :nome " +
           "AND c.ativo = true")
    Optional<ContaFinanceira> findByNomeAndEspacoFinanceiroId(
            @Param("espacoFinanceiroId") Long espacoFinanceiroId,
            @Param("nome") String nome);

    /**
     * Busca a conta "Padrão" de um espaço (usada em migração e fallback)
     */
    @Query("SELECT c FROM ContaFinanceira c " +
           "WHERE c.espacoFinanceiro.id = :espacoFinanceiroId " +
           "AND c.nome = 'Padrão' " +
           "AND c.ativo = true")
    Optional<ContaFinanceira> findContaPadraoByEspacoFinanceiroId(@Param("espacoFinanceiroId") Long espacoFinanceiroId);

    /**
     * Verifica se existe conta ativa com nome duplicado no espaço
     */
    @Query("SELECT COUNT(c) > 0 FROM ContaFinanceira c " +
           "WHERE c.espacoFinanceiro.id = :espacoFinanceiroId " +
           "AND c.nome = :nome " +
           "AND c.id != :contaId " +
           "AND c.ativo = true")
    boolean existeNomeDuplicado(
            @Param("espacoFinanceiroId") Long espacoFinanceiroId,
            @Param("nome") String nome,
            @Param("contaId") Long contaId);

    // TODO: FASE 2 - Ativar quando Movimentacao.java tiver FK para ContaFinanceira
    // @Query("SELECT COALESCE(c.saldoInicial, 0) + COALESCE(SUM(" +
    //        "CASE WHEN m.tipo = 'ENTRADA' THEN m.valor " +
    //        "     WHEN m.tipo = 'SAIDA' THEN -m.valor " +
    //        "     WHEN m.tipo = 'PAGAMENTO_FATURA' THEN -m.valor " +
    //        "     ELSE 0 END), 0) " +
    //        "FROM ContaFinanceira c " +
    //        "LEFT JOIN Movimentacao m ON m.contaFinanceira.id = c.id " +
    //        "WHERE c.id = :contaId " +
    //        "GROUP BY c.id, c.saldoInicial")
    // BigDecimal calcularSaldoAtual(@Param("contaId") Long contaId);
}
