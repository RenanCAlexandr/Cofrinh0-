package br.com.cofrinh0.conta;

import br.com.cofrinh0.comum.entidade.EntidadeBase;
import br.com.cofrinh0.comum.entidade.EntityBuilder;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiro;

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
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * Entidade de Conta Financeira
 * 
 * Armazena informações das contas de um espaço financeiro.
 * O saldo é SEMPRE calculado através de queries sobre movimentações,
 * NUNCA persistido (ver getSaldoAtual()).
 */
@Entity
@Table(name = "contas_financeiras", 
       uniqueConstraints = {@UniqueConstraint(columnNames = {"i_espacos_financeiros", "nome"})})
@SequenceGenerator(name = "seq_contas_financeiras", sequenceName = "seq_contas_financeiras", allocationSize = 1)
public class ContaFinanceira extends EntidadeBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_contas_financeiras")
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_espacos_financeiros", nullable = false)
    private EspacoFinanceiro espacoFinanceiro;

    @NotEmpty
    @Size(max = 100)
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 50)
    private TipoContaFinanceira tipo;

    @NotNull
    @Column(name = "saldo_inicial", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldoInicial;

    @NotNull
    @Column(name = "ativo", nullable = false)
    private Boolean ativo;

    protected ContaFinanceira() {
    }

    private ContaFinanceira(final Builder builder) {
        this.espacoFinanceiro = builder.espacoFinanceiro;
        this.nome = builder.nome;
        this.tipo = builder.tipo;
        this.saldoInicial = builder.saldoInicial != null ? builder.saldoInicial : BigDecimal.ZERO;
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

    public TipoContaFinanceira getTipo() {
        return tipo;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    /**
     * Calcula o saldo ATUAL da conta.
     * NUNCA persistido - sempre calculado sob demanda.
     * 
     * saldoAtual = saldoInicial + SUM(movimentações e aportes)
     * 
     * @return Saldo calculado (pode ser negativo)
     */
    @Transient
    public BigDecimal getSaldoAtual() {
        // TODO: Implementar cálculo de saldo através de queries
        // Por enquanto, retorna saldoInicial
        // Será calculado via ContaFinanceiraService com query optimizada
        return this.saldoInicial;
    }

    public void alterarNome(final String nome) {
        this.nome = nome;
    }

    public void alterarTipo(final TipoContaFinanceira tipo) {
        this.tipo = tipo;
    }

    public void alterarSaldoInicial(final BigDecimal saldoInicial) {
        this.saldoInicial = saldoInicial;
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

    public static class Builder extends EntityBuilder<ContaFinanceira> {

        private EspacoFinanceiro espacoFinanceiro;
        private String nome;
        private TipoContaFinanceira tipo;
        private BigDecimal saldoInicial;

        public Builder espacoFinanceiro(final EspacoFinanceiro espacoFinanceiro) {
            this.espacoFinanceiro = espacoFinanceiro;
            return this;
        }

        public Builder nome(final String nome) {
            this.nome = nome;
            return this;
        }

        public Builder tipo(final TipoContaFinanceira tipo) {
            this.tipo = tipo;
            return this;
        }

        public Builder saldoInicial(final BigDecimal saldoInicial) {
            this.saldoInicial = saldoInicial;
            return this;
        }

        @Override
        protected ContaFinanceira construir() {
            return new ContaFinanceira(this);
        }
    }
}
