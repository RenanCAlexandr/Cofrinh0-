package br.com.cofrinh0.cartao;

import br.com.cofrinh0.comum.entidade.EntidadeBase;
import br.com.cofrinh0.comum.entidade.EntityBuilder;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiro;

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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

@Entity
@Table(name = "cartoes_credito")
@SequenceGenerator(name = "seq_cartoes_credito", sequenceName = "seq_cartoes_credito", allocationSize = 1)
public class CartaoCredito extends EntidadeBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cartoes_credito")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_espacos_financeiros", nullable = false)
    private EspacoFinanceiro espacoFinanceiro;

    @NotEmpty
    @Size(max = 100)
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @NotNull
    @Column(name = "limite", nullable = false, precision = 15, scale = 2)
    private BigDecimal limite;

    @NotNull
    @Column(name = "dia_vencimento", nullable = false)
    private Integer diaVencimento;

    @NotNull
    @Column(name = "dia_fechamento", nullable = false)
    private Integer diaFechamento;

    @Size(max = 50)
    @Column(name = "bandeira", length = 50)
    private String bandeira;

    @NotNull
    @Column(name = "ativo", nullable = false)
    private Boolean ativo;

    protected CartaoCredito() {
    }

    private CartaoCredito(final Builder builder) {
        this.espacoFinanceiro = builder.espacoFinanceiro;
        this.nome = builder.nome;
        this.limite = builder.limite;
        this.diaVencimento = builder.diaVencimento;
        this.diaFechamento = builder.diaFechamento;
        this.bandeira = builder.bandeira;
        this.ativo = builder.ativo != null ? builder.ativo : true;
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

    public BigDecimal getLimite() {
        return limite;
    }

    public Integer getDiaVencimento() {
        return diaVencimento;
    }

    public Integer getDiaFechamento() {
        return diaFechamento;
    }

    public String getBandeira() {
        return bandeira;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setNome(final String nome) {
        this.nome = nome;
    }

    public void setLimite(final BigDecimal limite) {
        this.limite = limite;
    }

    public void setDiaVencimento(final Integer diaVencimento) {
        this.diaVencimento = diaVencimento;
    }

    public void setDiaFechamento(final Integer diaFechamento) {
        this.diaFechamento = diaFechamento;
    }

    public void setBandeira(final String bandeira) {
        this.bandeira = bandeira;
    }

    public void setAtivo(final Boolean ativo) {
        this.ativo = ativo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends EntityBuilder<CartaoCredito> {

        private EspacoFinanceiro espacoFinanceiro;
        private String nome;
        private BigDecimal limite;
        private Integer diaVencimento;
        private Integer diaFechamento;
        private String bandeira;
        private Boolean ativo;

        public Builder espacoFinanceiro(final EspacoFinanceiro espacoFinanceiro) {
            this.espacoFinanceiro = espacoFinanceiro;
            return this;
        }

        public Builder nome(final String nome) {
            this.nome = nome;
            return this;
        }

        public Builder limite(final BigDecimal limite) {
            this.limite = limite;
            return this;
        }

        public Builder diaVencimento(final Integer diaVencimento) {
            this.diaVencimento = diaVencimento;
            return this;
        }

        public Builder diaFechamento(final Integer diaFechamento) {
            this.diaFechamento = diaFechamento;
            return this;
        }

        public Builder bandeira(final String bandeira) {
            this.bandeira = bandeira;
            return this;
        }

        public Builder ativo(final Boolean ativo) {
            this.ativo = ativo;
            return this;
        }

        @Override
        protected CartaoCredito construir() {
            return new CartaoCredito(this);
        }
    }
}
