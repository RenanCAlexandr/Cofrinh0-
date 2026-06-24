package br.com.cofrinh0.conta;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Representação (DTO) de Conta Financeira para REST API
 */
public class ContaFinanceiraRepresentation implements Serializable {

    private Long id;
    private String nome;
    private String tipo;
    private BigDecimal saldoInicial;
    private BigDecimal saldoAtual;
    private Boolean ativo;

    public ContaFinanceiraRepresentation() {
    }

    public ContaFinanceiraRepresentation(final ContaFinanceira conta) {
        this.id = conta.getId();
        this.nome = conta.getNome();
        this.tipo = conta.getTipo().name();
        this.saldoInicial = conta.getSaldoInicial();
        this.saldoAtual = conta.getSaldoAtual(); // @Transient, sempre recalcula
        this.ativo = conta.getAtivo();
    }

    /**
     * Construtor com saldo precalculado (quando vindo de query)
     */
    public ContaFinanceiraRepresentation(final ContaFinanceira conta, final BigDecimal saldoAtualCalculado) {
        this.id = conta.getId();
        this.nome = conta.getNome();
        this.tipo = conta.getTipo().name();
        this.saldoInicial = conta.getSaldoInicial();
        this.saldoAtual = saldoAtualCalculado;
        this.ativo = conta.getAtivo();
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(final String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(final String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(final BigDecimal saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public BigDecimal getSaldoAtual() {
        return saldoAtual;
    }

    public void setSaldoAtual(final BigDecimal saldoAtual) {
        this.saldoAtual = saldoAtual;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(final Boolean ativo) {
        this.ativo = ativo;
    }

    /**
     * DTO para criação de nova conta
     */
    public static class Criar implements Serializable {

        private String nome;
        private String tipo;
        private BigDecimal saldoInicial;

        public String getNome() {
            return nome;
        }

        public void setNome(final String nome) {
            this.nome = nome;
        }

        public String getTipo() {
            return tipo;
        }

        public void setTipo(final String tipo) {
            this.tipo = tipo;
        }

        public BigDecimal getSaldoInicial() {
            return saldoInicial;
        }

        public void setSaldoInicial(final BigDecimal saldoInicial) {
            this.saldoInicial = saldoInicial;
        }
    }

    /**
     * DTO para edição de conta existente
     */
    public static class Editar implements Serializable {

        private String nome;
        private String tipo;
        private BigDecimal saldoInicial;
        private Boolean ativo;

        public String getNome() {
            return nome;
        }

        public void setNome(final String nome) {
            this.nome = nome;
        }

        public String getTipo() {
            return tipo;
        }

        public void setTipo(final String tipo) {
            this.tipo = tipo;
        }

        public BigDecimal getSaldoInicial() {
            return saldoInicial;
        }

        public void setSaldoInicial(final BigDecimal saldoInicial) {
            this.saldoInicial = saldoInicial;
        }

        public Boolean getAtivo() {
            return ativo;
        }

        public void setAtivo(final Boolean ativo) {
            this.ativo = ativo;
        }
    }
}
