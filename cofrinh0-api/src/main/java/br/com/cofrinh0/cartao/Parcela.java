package br.com.cofrinh0.cartao;

import br.com.cofrinh0.comum.entidade.EntidadeBase;
import br.com.cofrinh0.comum.entidade.EntityBuilder;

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
@Table(name = "parcelas")
@SequenceGenerator(name = "seq_parcelas", sequenceName = "seq_parcelas", allocationSize = 1)
public class Parcela extends EntidadeBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_parcelas")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_compras_cartao", nullable = false)
    private CompraCartao compraCartao;

    @NotNull
    @Column(name = "numero_parcela", nullable = false)
    private Integer numeroParcela;

    @NotNull
    @Column(name = "valor", nullable = false, precision = 15, scale = 2)
    private BigDecimal valor;

    @NotNull
    @Column(name = "dt_vencimento", nullable = false)
    private LocalDate dtVencimento;

    protected Parcela() {
    }

    private Parcela(final Builder builder) {
        this.compraCartao = builder.compraCartao;
        this.numeroParcela = builder.numeroParcela;
        this.valor = builder.valor;
        this.dtVencimento = builder.dtVencimento;
    }

    public Long getId() {
        return id;
    }

    public CompraCartao getCompraCartao() {
        return compraCartao;
    }

    public Integer getNumeroParcela() {
        return numeroParcela;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDate getDtVencimento() {
        return dtVencimento;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends EntityBuilder<Parcela> {

        private CompraCartao compraCartao;
        private Integer numeroParcela;
        private BigDecimal valor;
        private LocalDate dtVencimento;

        public Builder compraCartao(final CompraCartao compraCartao) {
            this.compraCartao = compraCartao;
            return this;
        }

        public Builder numeroParcela(final Integer numeroParcela) {
            this.numeroParcela = numeroParcela;
            return this;
        }

        public Builder valor(final BigDecimal valor) {
            this.valor = valor;
            return this;
        }

        public Builder dtVencimento(final LocalDate dtVencimento) {
            this.dtVencimento = dtVencimento;
            return this;
        }

        @Override
        protected Parcela construir() {
            return new Parcela(this);
        }
    }
}
