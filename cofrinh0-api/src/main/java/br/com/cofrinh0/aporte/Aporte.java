package br.com.cofrinh0.aporte;

import br.com.cofrinh0.cofrinho.Cofrinho;
import br.com.cofrinh0.usuario.Usuario;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entity: Aporte
 * 
 * Representa um depósito/contribuição para um Cofrinho.
 * 
 * Regras:
 * - RN013: valor > 0
 * - RN014: dataAporte não pode ser no futuro (dataAporte <= hoje)
 * - Cada aporte é imutável após criação (soft delete via ativo = false)
 */
@Entity
@Table(name = "aportes")
public class Aporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_cofrinhos", nullable = false)
    private Cofrinho cofrinho;

    @Column(name = "valor", nullable = false)
    private BigDecimal valor;

    @Column(name = "data_aporte", nullable = false)
    private LocalDate dataAporte;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "i_usuarios")
    private Usuario responsavel;

    @Column(name = "descricao", length = 500)
    private String descricao;

    @CreationTimestamp
    @Column(name = "dt_criacao", nullable = false, updatable = false)
    private LocalDateTime dtCriacao;

    @Column(name = "ativo", nullable = false)
    private Boolean ativo = true;

    // ===== CONSTRUCTORS =====

    public Aporte() {
    }

    private Aporte(final Builder builder) {
        this.id = builder.id;
        this.cofrinho = builder.cofrinho;
        this.valor = builder.valor;
        this.dataAporte = builder.dataAporte;
        this.responsavel = builder.responsavel;
        this.descricao = builder.descricao;
        this.dtCriacao = builder.dtCriacao;
        this.ativo = builder.ativo;
    }

    // ===== BUILDER =====

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private Cofrinho cofrinho;
        private BigDecimal valor;
        private LocalDate dataAporte;
        private Usuario responsavel;
        private String descricao;
        private LocalDateTime dtCriacao;
        private Boolean ativo = true;

        public Builder id(final Long id) {
            this.id = id;
            return this;
        }

        public Builder cofrinho(final Cofrinho cofrinho) {
            this.cofrinho = cofrinho;
            return this;
        }

        public Builder valor(final BigDecimal valor) {
            this.valor = valor;
            return this;
        }

        public Builder dataAporte(final LocalDate dataAporte) {
            this.dataAporte = dataAporte;
            return this;
        }

        public Builder responsavel(final Usuario responsavel) {
            this.responsavel = responsavel;
            return this;
        }

        public Builder descricao(final String descricao) {
            this.descricao = descricao;
            return this;
        }

        public Builder dtCriacao(final LocalDateTime dtCriacao) {
            this.dtCriacao = dtCriacao;
            return this;
        }

        public Builder ativo(final Boolean ativo) {
            this.ativo = ativo;
            return this;
        }

        public Aporte build() {
            return new Aporte(this);
        }
    }

    // ===== GETTERS AND SETTERS =====

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public Cofrinho getCofrinho() {
        return cofrinho;
    }

    public void setCofrinho(final Cofrinho cofrinho) {
        this.cofrinho = cofrinho;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(final BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDate getDataAporte() {
        return dataAporte;
    }

    public void setDataAporte(final LocalDate dataAporte) {
        this.dataAporte = dataAporte;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(final Usuario responsavel) {
        this.responsavel = responsavel;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(final String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDtCriacao() {
        return dtCriacao;
    }

    public void setDtCriacao(final LocalDateTime dtCriacao) {
        this.dtCriacao = dtCriacao;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(final Boolean ativo) {
        this.ativo = ativo;
    }
}
