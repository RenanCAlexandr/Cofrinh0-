package br.com.cofrinh0.espacofinanceiro;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConviteRepository extends JpaRepository<Convite, Long> {

    List<Convite> findByEmailConvidadoAndStatus(String emailConvidado, StatusConvite status);

    List<Convite> findByEspacoFinanceiroId(Long espacoFinanceiroId);

    boolean existsByEspacoFinanceiroAndEmailConvidadoAndStatus(
            EspacoFinanceiro espacoFinanceiro, String emailConvidado, StatusConvite status);
}
