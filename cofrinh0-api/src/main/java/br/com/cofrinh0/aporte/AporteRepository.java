package br.com.cofrinh0.aporte;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository: Aporte
 * 
 * Queries otimizadas com índices em:
 * - i_cofrinhos
 * - data_aporte
 */
@Repository
public interface AporteRepository extends JpaRepository<Aporte, Long> {

    /**
     * Lista todos os aportes de um cofrinho, ordenados por data (DESC)
     * 
     * Query otimizada: usa índice i_cofrinhos
     */
    @Query("SELECT a FROM Aporte a WHERE a.cofrinho.id = :cofrinhoId AND a.ativo = true ORDER BY a.dataAporte DESC")
    List<Aporte> findByCofrinhoIdOrdenado(@Param("cofrinhoId") final Long cofrinhoId);

    /**
     * Calcula a soma de todos os aportes de um cofrinho
     * 
     * Retorna 0 se não houver aportes, nunca null
     */
    @Query("SELECT COALESCE(SUM(a.valor), 0) FROM Aporte a WHERE a.cofrinho.id = :cofrinhoId AND a.ativo = true")
    BigDecimal sumValorByCofrinhoId(@Param("cofrinhoId") final Long cofrinhoId);

    /**
     * Conta quantos aportes ativos tem um cofrinho
     */
    @Query("SELECT COUNT(a) FROM Aporte a WHERE a.cofrinho.id = :cofrinhoId AND a.ativo = true")
    Long countByCofrinhoId(@Param("cofrinhoId") final Long cofrinhoId);

    /**
     * Valida se um aporte pertence a um cofrinho específico
     */
    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM Aporte a WHERE a.id = :aporteId AND a.cofrinho.id = :cofrinhoId AND a.ativo = true")
    boolean existsAtivoByIdAndCofrinhoId(@Param("aporteId") final Long aporteId, @Param("cofrinhoId") final Long cofrinhoId);
}
