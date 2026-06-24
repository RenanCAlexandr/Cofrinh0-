package br.com.cofrinh0.movimentacao;

import br.com.cofrinh0.categoria.Categoria;
import br.com.cofrinh0.comum.entidade.EntidadeBase;
import br.com.cofrinh0.comum.entidade.EntityBuilder;
import br.com.cofrinh0.conta.ContaFinanceira;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiro;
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
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "movimentacoes")
@SequenceGenerator(name = "seq_movimentacoes", sequenceName = "seq_movimentacoes", allocationSize = 1)
public class Movimentacao extends EntidadeBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_movimentacoes")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_espacos_financeiros", nullable = false)
    private EspacoFinanceiro espacoFinanceiro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_categorias", nullable = false)
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_usuarios", nullable = false)
    private Usuario responsavel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_contas_financeiras", nullable = false)
    private ContaFinanceira contaFinanceira;

    @NotNull
    @Column(name = "valor", nullable = false, precision = 15, scale = 2)
    private BigDecimal valor;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 10)
    private TipoMovimentacao tipo;

    @NotNull
    @Column(name = "dt_movimentacao", nullable = false)
    private LocalDate dtMovimentacao;

    @Column(name = "descricao", length = 500)
    private String descricao;

    protected Movimentacao() {
    }

    private Movimentacao(final Builder builder) {
        this.espacoFinanceiro = builder.espacoFinanceiro;
        this.categoria = builder.categoria;
        this.responsavel = builder.responsavel;
        this.contaFinanceira = builder.contaFinanceira;
        this.valor = builder.valor;
        this.tipo = builder.tipo;
        this.dtMovimentacao = builder.dtMovimentacao;
        this.descricao = builder.descricao;
    }

    public Long getId() {
        return id;
    }

    public EspacoFinanceiro getEspacoFinanceiro() {
        return espacoFinanceiro;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public ContaFinanceira getContaFinanceira() {
        return contaFinanceira;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public LocalDate getDtMovimentacao() {
        return dtMovimentacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setCategoria(final Categoria categoria) {
        this.categoria = categoria;
    }

    public void setContaFinanceira(final ContaFinanceira contaFinanceira) {
        this.contaFinanceira = contaFinanceira;
    }

    public void setValor(final BigDecimal valor) {
        this.valor = valor;
    }

    public void setTipo(final TipoMovimentacao tipo) {
        this.tipo = tipo;
    }

    public void setDtMovimentacao(final LocalDate dtMovimentacao) {
        this.dtMovimentacao = dtMovimentacao;
    }

    public void setDescricao(final String descricao) {
        this.descricao = descricao;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends EntityBuilder<Movimentacao> {

        private EspacoFinanceiro espacoFinanceiro;
        private Categoria categoria;
        private Usuario responsavel;
        private ContaFinanceira contaFinanceira;
        private BigDecimal valor;
        private TipoMovimentacao tipo;
        private LocalDate dtMovimentacao;
        private String descricao;

        public Builder espacoFinanceiro(final EspacoFinanceiro espacoFinanceiro) {
            this.espacoFinanceiro = espacoFinanceiro;
            return this;
        }

        public Builder categoria(final Categoria categoria) {
            this.categoria = categoria;
            return this;
        }

        public Builder responsavel(final Usuario responsavel) {
            this.responsavel = responsavel;
            return this;
        }

        public Builder contaFinanceira(final ContaFinanceira contaFinanceira) {
            this.contaFinanceira = contaFinanceira;
            return this;
        }

        public Builder valor(final BigDecimal valor) {
            this.valor = valor;
            return this;
        }

        public Builder tipo(final TipoMovimentacao tipo) {
            this.tipo = tipo;
            return this;
        }

        public Builder dtMovimentacao(final LocalDate dtMovimentacao) {
            this.dtMovimentacao = dtMovimentacao;
            return this;
        }

        public Builder descricao(final String descricao) {
            this.descricao = descricao;
            return this;
        }

        @Override
        protected Movimentacao construir() {
            return new Movimentacao(this);
        }
    }
}
