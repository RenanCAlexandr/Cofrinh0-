package br.com.cofrinh0.cartao;

import br.com.cofrinh0.categoria.Categoria;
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
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "compras_cartao")
@SequenceGenerator(name = "seq_compras_cartao", sequenceName = "seq_compras_cartao", allocationSize = 1)
public class CompraCartao extends EntidadeBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_compras_cartao")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_cartoes_credito", nullable = false)
    private CartaoCredito cartaoCredito;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_categorias", nullable = false)
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_usuarios", nullable = false)
    private Usuario responsavel;

    @NotNull
    @Column(name = "valor_total", nullable = false, precision = 15, scale = 2)
    private BigDecimal valorTotal;

    @NotNull
    @Column(name = "quantidade_parcelas", nullable = false)
    private Integer quantidadeParcelas;

    @Column(name = "descricao", length = 500)
    private String descricao;

    @NotNull
    @Column(name = "dt_compra", nullable = false)
    private LocalDate dtCompra;

    protected CompraCartao() {
    }

    private CompraCartao(final Builder builder) {
        this.cartaoCredito = builder.cartaoCredito;
        this.categoria = builder.categoria;
        this.responsavel = builder.responsavel;
        this.valorTotal = builder.valorTotal;
        this.quantidadeParcelas = builder.quantidadeParcelas;
        this.descricao = builder.descricao;
        this.dtCompra = builder.dtCompra;
    }

    public Long getId() {
        return id;
    }

    public CartaoCredito getCartaoCredito() {
        return cartaoCredito;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public Integer getQuantidadeParcelas() {
        return quantidadeParcelas;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDtCompra() {
        return dtCompra;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends EntityBuilder<CompraCartao> {

        private CartaoCredito cartaoCredito;
        private Categoria categoria;
        private Usuario responsavel;
        private BigDecimal valorTotal;
        private Integer quantidadeParcelas;
        private String descricao;
        private LocalDate dtCompra;

        public Builder cartaoCredito(final CartaoCredito cartaoCredito) {
            this.cartaoCredito = cartaoCredito;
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

        public Builder valorTotal(final BigDecimal valorTotal) {
            this.valorTotal = valorTotal;
            return this;
        }

        public Builder quantidadeParcelas(final Integer quantidadeParcelas) {
            this.quantidadeParcelas = quantidadeParcelas;
            return this;
        }

        public Builder descricao(final String descricao) {
            this.descricao = descricao;
            return this;
        }

        public Builder dtCompra(final LocalDate dtCompra) {
            this.dtCompra = dtCompra;
            return this;
        }

        @Override
        protected CompraCartao construir() {
            return new CompraCartao(this);
        }
    }
}
