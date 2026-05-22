package br.com.cofrinh0.espacofinanceiro;

import br.com.cofrinh0.comum.entidade.EntidadeBase;
import br.com.cofrinh0.comum.entidade.EntityBuilder;
import br.com.cofrinh0.usuario.Usuario;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "participantes")
@SequenceGenerator(name = "seq_participantes", sequenceName = "seq_participantes", allocationSize = 1)
public class Participante extends EntidadeBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_participantes")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_usuarios", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_espacos_financeiros", nullable = false)
    private EspacoFinanceiro espacoFinanceiro;

    @Enumerated(EnumType.STRING)
    @Column(name = "papel", nullable = false, length = 20)
    private PapelParticipante papel;

    protected Participante() {
    }

    private Participante(final Builder builder) {
        this.usuario = builder.usuario;
        this.espacoFinanceiro = builder.espacoFinanceiro;
        this.papel = builder.papel;
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public EspacoFinanceiro getEspacoFinanceiro() {
        return espacoFinanceiro;
    }

    public PapelParticipante getPapel() {
        return papel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends EntityBuilder<Participante> {

        private Usuario usuario;
        private EspacoFinanceiro espacoFinanceiro;
        private PapelParticipante papel;

        public Builder usuario(final Usuario usuario) {
            this.usuario = usuario;
            return this;
        }

        public Builder espacoFinanceiro(final EspacoFinanceiro espacoFinanceiro) {
            this.espacoFinanceiro = espacoFinanceiro;
            return this;
        }

        public Builder papel(final PapelParticipante papel) {
            this.papel = papel;
            return this;
        }

        @Override
        protected Participante construir() {
            return new Participante(this);
        }
    }
}
