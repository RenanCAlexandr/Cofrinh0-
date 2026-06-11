package br.com.cofrinh0.cartao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ParcelaRepository extends JpaRepository<Parcela, Long> {

    List<Parcela> findByCompraCartaoId(Long compraCartaoId);

    void deleteByCompraCartaoId(Long compraCartaoId);

    @Query("SELECT p FROM Parcela p " +
            "WHERE p.compraCartao.cartaoCredito.id = :cartaoId " +
            "AND p.dtVencimento >= :dtInicio " +
            "AND p.dtVencimento <= :dtFim " +
            "ORDER BY p.dtVencimento ASC")
    List<Parcela> buscarParcelasPorCartaoEPeriodo(
            @Param("cartaoId") Long cartaoId,
            @Param("dtInicio") LocalDate dtInicio,
            @Param("dtFim") LocalDate dtFim);

    @Query("SELECT COALESCE(SUM(p.valor), 0) FROM Parcela p " +
            "WHERE p.compraCartao.cartaoCredito.id = :cartaoId " +
            "AND p.dtVencimento >= :dtInicio " +
            "AND p.dtVencimento <= :dtFim")
    BigDecimal somarParcelasPorCartaoEPeriodo(
            @Param("cartaoId") Long cartaoId,
            @Param("dtInicio") LocalDate dtInicio,
            @Param("dtFim") LocalDate dtFim);
}
