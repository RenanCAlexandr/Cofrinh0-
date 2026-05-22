package br.com.cofrinh0.espacofinanceiro;

import br.com.cofrinh0.comum.entidade.EntidadeBase;
import br.com.cofrinh0.comum.entidade.EntityBuilder;
import br.com.cofrinh0.usuario.Usuario;

import javax.persistence.Column;
import javax.persistence.Entity;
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
@Table(name = "espacos_financeiros")
@SequenceGenerator(name = "seq_espacos_financeiros", sequenceName = "seq_espacos_financeiros", allocationSize = 1)
public class EspacoFinanceiro extends EntidadeBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_espacos_financeiros")
    private Long id;

    @NotEmpty
    @Size(max = 100)
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_usuarios_criador", nullable = false)
    private Usuario criador;

    protected EspacoFinanceiro() {
    }

    private EspacoFinanceiro(final Builder builder) {
        this.nome = builder.nome;
        this.criador = builder.criador;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Usuario getCriador() {
        return criador;
    }

    public void alterarNome(final String nome) {
        this.nome = nome;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends EntityBuilder<EspacoFinanceiro> {

        private String nome;
        private Usuario criador;

        public Builder nome(final String nome) {
            this.nome = nome;
            return this;
        }

        public Builder criador(final Usuario criador) {
            this.criador = criador;
            return this;
        }

        @Override
        protected EspacoFinanceiro construir() {
            return new EspacoFinanceiro(this);
        }
    }
}
