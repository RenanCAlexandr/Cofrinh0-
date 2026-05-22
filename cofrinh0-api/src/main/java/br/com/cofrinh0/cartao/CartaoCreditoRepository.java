package br.com.cofrinh0.cartao;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartaoCreditoRepository extends JpaRepository<CartaoCredito, Long> {

    List<CartaoCredito> findByEspacoFinanceiroId(Long espacoFinanceiroId);
}
