package br.com.cofrinh0.cofrinho;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository: Cofrinho
 * 
 * Queries otimizadas com índices em:
 * - i_espacos_financeiros
 * - ativo
 */
@Repository
public interface CofrinhoRepository extends JpaRepository<Cofrinho, Long> {

    /**
     * Lista todos os cofrinhos ativos de um espaço, ordenados por nome
     * 
     * Query otimizada: usa índice (i_espacos_financeiros, ativo)
     */
    @Query("SELECT c FROM Cofrinho c WHERE c.espacoFinanceiro.id = :espacoId AND c.ativo = true ORDER BY c.nome ASC")
    List<Cofrinho> findAtivosByEspacoFinanceiroIdOrdenado(@Param("espacoId") final Long espacoId);

    /**
     * Lista todos os cofrinhos (ativos e inativos) de um espaço com paginação
     */
    @Query("SELECT c FROM Cofrinho c WHERE c.espacoFinanceiro.id = :espacoId ORDER BY c.nome ASC")
    Page<Cofrinho> findAllByEspacoFinanceiroId(@Param("espacoId") final Long espacoId, final Pageable pageable);

    /**
     * Obtém um cofrinho específico apenas se estiver ativo
     */
    @Query("SELECT c FROM Cofrinho c WHERE c.id = :cofrinhoId AND c.ativo = true")
    Optional<Cofrinho> findAtivoById(@Param("cofrinhoId") final Long cofrinhoId);

    /**
     * Valida se um cofrinho pertence a um espaço específico
     */
    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Cofrinho c WHERE c.id = :cofrinhoId AND c.espacoFinanceiro.id = :espacoId AND c.ativo = true")
    boolean existsAtivoByIdAndEspacoId(@Param("cofrinhoId") final Long cofrinhoId, @Param("espacoId") final Long espacoId);
}
