package br.com.cofrinh0.categoria;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findByEspacoFinanceiroId(Long espacoFinanceiroId);

    List<Categoria> findByEspacoFinanceiroIdAndAtivoTrue(Long espacoFinanceiroId);
}
