package br.com.cofrinh0.categoria;

import br.com.cofrinh0.comum.entidade.EntidadeBase;
import br.com.cofrinh0.comum.entidade.EntityBuilder;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiro;
import br.com.cofrinh0.movimentacao.TipoMovimentacao;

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
@Table(name = "categorias")
@SequenceGenerator(name = "seq_categorias", sequenceName = "seq_categorias", allocationSize = 1)
public class Categoria extends EntidadeBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_categorias")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_espacos_financeiros", nullable = false)
    private EspacoFinanceiro espacoFinanceiro;

    @NotEmpty
    @Size(max = 100)
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", length = 10)
    private TipoMovimentacao tipo;

    @Column(name = "ativo", nullable = false)
    private Boolean ativo;

    protected Categoria() {
    }

    private Categoria(final Builder builder) {
        this.espacoFinanceiro = builder.espacoFinanceiro;
        this.nome = builder.nome;
        this.tipo = builder.tipo;
        this.ativo = true;
    }

    public Long getId() {
        return id;
    }

    public EspacoFinanceiro getEspacoFinanceiro() {
        return espacoFinanceiro;
    }

    public String getNome() {
        return nome;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void alterarNome(final String nome) {
        this.nome = nome;
    }

    public void alterarTipo(final TipoMovimentacao tipo) {
        this.tipo = tipo;
    }

    public void setAtivo(final Boolean ativo) {
        this.ativo = ativo;
    }

    public void desativar() {
        this.ativo = false;
    }

    public void ativar() {
        this.ativo = true;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends EntityBuilder<Categoria> {

        private EspacoFinanceiro espacoFinanceiro;
        private String nome;
        private TipoMovimentacao tipo;

        public Builder espacoFinanceiro(final EspacoFinanceiro espacoFinanceiro) {
            this.espacoFinanceiro = espacoFinanceiro;
            return this;
        }

        public Builder nome(final String nome) {
            this.nome = nome;
            return this;
        }

        public Builder tipo(final TipoMovimentacao tipo) {
            this.tipo = tipo;
            return this;
        }

        @Override
        protected Categoria construir() {
            return new Categoria(this);
        }
    }
}
