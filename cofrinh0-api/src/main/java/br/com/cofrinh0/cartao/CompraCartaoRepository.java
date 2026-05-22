package br.com.cofrinh0.cartao;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompraCartaoRepository extends JpaRepository<CompraCartao, Long> {

    List<CompraCartao> findByCartaoCreditoId(Long cartaoCreditoId);
}
