package br.com.cofrinh0.movimentacao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    Page<Movimentacao> findByEspacoFinanceiroIdOrderByDtMovimentacaoDesc(Long espacoFinanceiroId, Pageable pageable);

    @Query("SELECT m FROM Movimentacao m WHERE m.espacoFinanceiro.id = :espacoId " +
            "ORDER BY m.dtMovimentacao DESC, " +
            "CASE WHEN m.tipo = 'ENTRADA' THEN 0 ELSE 1 END ASC, " +
            "m.descricao ASC, m.responsavel.nome ASC")
    Page<Movimentacao> findByEspacoFinanceiroOrderByDtMovimentacaoDescTipoDescricao(
            @Param("espacoId") Long espacoId,
            Pageable pageable);

    @Query("SELECT m FROM Movimentacao m WHERE m.espacoFinanceiro.id = :espacoId " +
            "AND (:dtInicio IS NULL OR m.dtMovimentacao >= :dtInicio) " +
            "AND (:dtFim IS NULL OR m.dtMovimentacao <= :dtFim) " +
            "AND (:categoriaId IS NULL OR m.categoria.id = :categoriaId) " +
            "AND (:responsavelId IS NULL OR m.responsavel.id = :responsavelId) " +
            "AND (:tipo IS NULL OR m.tipo = :tipo) " +
            "AND (:valorMinimo IS NULL OR m.valor >= :valorMinimo) " +
            "AND (:valorMaximo IS NULL OR m.valor <= :valorMaximo) " +
            "ORDER BY m.dtMovimentacao DESC, " +
            "CASE WHEN m.tipo = 'ENTRADA' THEN 0 ELSE 1 END ASC, " +
            "m.descricao ASC, m.responsavel.nome ASC")
    Page<Movimentacao> buscarComFiltros(
            @Param("espacoId") Long espacoId,
            @Param("dtInicio") LocalDate dtInicio,
            @Param("dtFim") LocalDate dtFim,
            @Param("categoriaId") Long categoriaId,
            @Param("responsavelId") Long responsavelId,
            @Param("tipo") TipoMovimentacao tipo,
            @Param("valorMinimo") BigDecimal valorMinimo,
            @Param("valorMaximo") BigDecimal valorMaximo,
            Pageable pageable);

    @Query("SELECT COALESCE(SUM(m.valor), 0) FROM Movimentacao m " +
            "WHERE m.espacoFinanceiro.id = :espacoId AND m.tipo = :tipo " +
            "AND m.dtMovimentacao >= :dtInicio AND m.dtMovimentacao <= :dtFim")
    BigDecimal somarPorTipoEPeriodo(
            @Param("espacoId") Long espacoId,
            @Param("tipo") TipoMovimentacao tipo,
            @Param("dtInicio") LocalDate dtInicio,
            @Param("dtFim") LocalDate dtFim);
}
