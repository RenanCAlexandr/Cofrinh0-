package br.com.cofrinh0.categoria;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findByEspacoFinanceiroId(Long espacoFinanceiroId);

    List<Categoria> findByEspacoFinanceiroIdAndAtivoTrue(Long espacoFinanceiroId);

    @Query("SELECT c FROM Categoria c WHERE c.espacoFinanceiro.id = :espacoId AND c.ativo = true " +
           "ORDER BY c.tipo ASC, c.nome ASC, c.ativo DESC")
    List<Categoria> findByEspacoFinanceiroIdAndAtivoTrueOrdered(@Param("espacoId") Long espacoId);
}
