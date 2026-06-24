package br.com.cofrinh0.cofrinho;

import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiro;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entity: Cofrinho
 * 
 * Representa uma meta informativa (não debita automaticamente).
 * O saldo do cofrinho é DERIVADO: soma dos aportes.
 * 
 * Regras:
 * - RN011: valorAlvo > 0
 * - RN012: dataPrevista não pode ser no passado
 * - RN015: saldoAtual é @Transient, derivado de SUM(aportes.valor)
 * - RN016: status = ALCANCADO quando saldoAtual >= valorAlvo (calculado, não setado)
 */
@Entity
@Table(name = "cofrinhos")
public class Cofrinho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_espacos_financeiros", nullable = false)
    private EspacoFinanceiro espacoFinanceiro;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "descricao", length = 500)
    private String descricao;

    @Column(name = "valor_alvo", nullable = false)
    private BigDecimal valorAlvo;

    @Column(name = "data_prevista")
    private LocalDate dataPrevista;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private StatusCofrinho status = StatusCofrinho.ATIVO;

    @CreationTimestamp
    @Column(name = "dt_criacao", nullable = false, updatable = false)
    private LocalDateTime dtCriacao;

    @UpdateTimestamp
    @Column(name = "dt_ultima_atualizacao")
    private LocalDateTime dtUltimaAtualizacao;

    @Column(name = "ativo", nullable = false)
    private Boolean ativo = true;

    // ===== TRANSIENT FIELDS (Derived, not persisted) =====

    /**
     * Saldo atual do cofrinho: SUM(aportes.valor) onde cofrinho_id = id
     * Derivado em tempo de execução, nunca persistido em BD
     */
    @Transient
    private BigDecimal saldoAtual;

    /**
     * Percentual de progresso: (saldoAtual / valorAlvo) * 100
     * Derivado em tempo de execução
     */
    @Transient
    private Double percentualProgresso;

    // ===== CONSTRUCTORS =====

    public Cofrinho() {
    }

    private Cofrinho(final Builder builder) {
        this.id = builder.id;
        this.espacoFinanceiro = builder.espacoFinanceiro;
        this.nome = builder.nome;
        this.descricao = builder.descricao;
        this.valorAlvo = builder.valorAlvo;
        this.dataPrevista = builder.dataPrevista;
        this.status = builder.status;
        this.dtCriacao = builder.dtCriacao;
        this.dtUltimaAtualizacao = builder.dtUltimaAtualizacao;
        this.ativo = builder.ativo;
        this.saldoAtual = builder.saldoAtual;
        this.percentualProgresso = builder.percentualProgresso;
    }

    // ===== BUILDER =====

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private EspacoFinanceiro espacoFinanceiro;
        private String nome;
        private String descricao;
        private BigDecimal valorAlvo;
        private LocalDate dataPrevista;
        private StatusCofrinho status = StatusCofrinho.ATIVO;
        private LocalDateTime dtCriacao;
        private LocalDateTime dtUltimaAtualizacao;
        private Boolean ativo = true;
        private BigDecimal saldoAtual;
        private Double percentualProgresso;

        public Builder id(final Long id) {
            this.id = id;
            return this;
        }

        public Builder espacoFinanceiro(final EspacoFinanceiro espacoFinanceiro) {
            this.espacoFinanceiro = espacoFinanceiro;
            return this;
        }

        public Builder nome(final String nome) {
            this.nome = nome;
            return this;
        }

        public Builder descricao(final String descricao) {
            this.descricao = descricao;
            return this;
        }

        public Builder valorAlvo(final BigDecimal valorAlvo) {
            this.valorAlvo = valorAlvo;
            return this;
        }

        public Builder dataPrevista(final LocalDate dataPrevista) {
            this.dataPrevista = dataPrevista;
            return this;
        }

        public Builder status(final StatusCofrinho status) {
            this.status = status;
            return this;
        }

        public Builder dtCriacao(final LocalDateTime dtCriacao) {
            this.dtCriacao = dtCriacao;
            return this;
        }

        public Builder dtUltimaAtualizacao(final LocalDateTime dtUltimaAtualizacao) {
            this.dtUltimaAtualizacao = dtUltimaAtualizacao;
            return this;
        }

        public Builder ativo(final Boolean ativo) {
            this.ativo = ativo;
            return this;
        }

        public Builder saldoAtual(final BigDecimal saldoAtual) {
            this.saldoAtual = saldoAtual;
            return this;
        }

        public Builder percentualProgresso(final Double percentualProgresso) {
            this.percentualProgresso = percentualProgresso;
            return this;
        }

        public Cofrinho build() {
            return new Cofrinho(this);
        }
    }

    // ===== GETTERS AND SETTERS =====

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public EspacoFinanceiro getEspacoFinanceiro() {
        return espacoFinanceiro;
    }

    public void setEspacoFinanceiro(final EspacoFinanceiro espacoFinanceiro) {
        this.espacoFinanceiro = espacoFinanceiro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(final String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(final String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getValorAlvo() {
        return valorAlvo;
    }

    public void setValorAlvo(final BigDecimal valorAlvo) {
        this.valorAlvo = valorAlvo;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public void setDataPrevista(final LocalDate dataPrevista) {
        this.dataPrevista = dataPrevista;
    }

    public StatusCofrinho getStatus() {
        return status;
    }

    public void setStatus(final StatusCofrinho status) {
        this.status = status;
    }

    public LocalDateTime getDtCriacao() {
        return dtCriacao;
    }

    public void setDtCriacao(final LocalDateTime dtCriacao) {
        this.dtCriacao = dtCriacao;
    }

    public LocalDateTime getDtUltimaAtualizacao() {
        return dtUltimaAtualizacao;
    }

    public void setDtUltimaAtualizacao(final LocalDateTime dtUltimaAtualizacao) {
        this.dtUltimaAtualizacao = dtUltimaAtualizacao;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(final Boolean ativo) {
        this.ativo = ativo;
    }

    public BigDecimal getSaldoAtual() {
        return saldoAtual;
    }

    public void setSaldoAtual(final BigDecimal saldoAtual) {
        this.saldoAtual = saldoAtual;
    }

    public Double getPercentualProgresso() {
        return percentualProgresso;
    }

    public void setPercentualProgresso(final Double percentualProgresso) {
        this.percentualProgresso = percentualProgresso;
    }
}
