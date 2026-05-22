package br.com.cofrinh0.espacofinanceiro;

import java.util.List;
import java.util.stream.Collectors;

public class EspacoFinanceiroRepresentation {

    private final Long id;
    private final String nome;
    private final String criador;
    private final List<ParticipanteRepresentation> participantes;

    public EspacoFinanceiroRepresentation(final EspacoFinanceiro espaco, final List<Participante> participantes) {
        this.id = espaco.getId();
        this.nome = espaco.getNome();
        this.criador = espaco.getCriador().getNome();
        this.participantes = participantes.stream()
                .map(ParticipanteRepresentation::new)
                .collect(Collectors.toList());
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCriador() {
        return criador;
    }

    public List<ParticipanteRepresentation> getParticipantes() {
        return participantes;
    }

    public static class ParticipanteRepresentation {

        private final Long id;
        private final String nome;
        private final String email;
        private final String papel;

        public ParticipanteRepresentation(final Participante participante) {
            this.id = participante.getId();
            this.nome = participante.getUsuario().getNome();
            this.email = participante.getUsuario().getEmail();
            this.papel = participante.getPapel().name();
        }

        public Long getId() {
            return id;
        }

        public String getNome() {
            return nome;
        }

        public String getEmail() {
            return email;
        }

        public String getPapel() {
            return papel;
        }
    }
}
