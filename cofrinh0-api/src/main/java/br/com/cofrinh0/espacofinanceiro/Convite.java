package br.com.cofrinh0.espacofinanceiro;

import br.com.cofrinh0.comum.entidade.EntidadeBase;
import br.com.cofrinh0.comum.entidade.EntityBuilder;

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
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

@Entity
@Table(name = "convites")
@SequenceGenerator(name = "seq_convites", sequenceName = "seq_convites", allocationSize = 1)
public class Convite extends EntidadeBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_convites")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_espacos_financeiros", nullable = false)
    private EspacoFinanceiro espacoFinanceiro;

    @NotEmpty
    @Size(max = 200)
    @Column(name = "email_convidado", nullable = false, length = 200)
    private String emailConvidado;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusConvite status;

    protected Convite() {
    }

    private Convite(final Builder builder) {
        this.espacoFinanceiro = builder.espacoFinanceiro;
        this.emailConvidado = builder.emailConvidado;
        this.status = StatusConvite.PENDENTE;
    }

    public Long getId() {
        return id;
    }

    public EspacoFinanceiro getEspacoFinanceiro() {
        return espacoFinanceiro;
    }

    public String getEmailConvidado() {
        return emailConvidado;
    }

    public StatusConvite getStatus() {
        return status;
    }

    public void aceitar() {
        this.status = StatusConvite.ACEITO;
    }

    public void recusar() {
        this.status = StatusConvite.RECUSADO;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends EntityBuilder<Convite> {

        private EspacoFinanceiro espacoFinanceiro;
        private String emailConvidado;

        public Builder espacoFinanceiro(final EspacoFinanceiro espacoFinanceiro) {
            this.espacoFinanceiro = espacoFinanceiro;
            return this;
        }

        public Builder emailConvidado(final String emailConvidado) {
            this.emailConvidado = emailConvidado;
            return this;
        }

        @Override
        protected Convite construir() {
            return new Convite(this);
        }
    }
}
