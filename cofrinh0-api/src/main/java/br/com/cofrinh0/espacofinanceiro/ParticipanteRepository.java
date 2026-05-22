package br.com.cofrinh0.espacofinanceiro;

import br.com.cofrinh0.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ParticipanteRepository extends JpaRepository<Participante, Long> {

    @Query("SELECT p FROM Participante p WHERE p.usuario.id = :usuarioId")
    List<Participante> buscarPorUsuarioId(@Param("usuarioId") Long usuarioId);

    @Query("SELECT p FROM Participante p WHERE p.espacoFinanceiro.id = :espacoId")
    List<Participante> buscarPorEspacoFinanceiroId(@Param("espacoId") Long espacoId);

    boolean existsByUsuarioAndEspacoFinanceiro(Usuario usuario, EspacoFinanceiro espacoFinanceiro);
}
