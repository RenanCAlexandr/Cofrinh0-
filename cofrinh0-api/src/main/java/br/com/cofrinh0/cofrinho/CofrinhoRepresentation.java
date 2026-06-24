package br.com.cofrinh0.cofrinho;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * CofrinhoRepresentation
 * 
 * DTOs para transferência de dados de Cofrinho entre frontend e backend.
 * Cada classe interna representa um contexto específico (criar, editar, listar).
 */
public class CofrinhoRepresentation {

    /**
     * Criar
     * Payload recebido ao criar novo cofrinho.
     * 
     * Validações:
     * - nome: obrigatório, não vazio
     * - valorAlvo: obrigatório, > 0 (RN011)
     * - dataPrevista: opcional, mas não pode ser no passado (RN012)
     */
    public static class Criar implements Serializable {
        private static final long serialVersionUID = 1L;

        @NotBlank(message = "Nome é obrigatório")
        private String nome;

        private String descricao;

        @NotNull(message = "Valor alvo é obrigatório")
        @DecimalMin(value = "0.01", message = "Valor alvo deve ser maior que zero")
        private BigDecimal valorAlvo;

        @JsonFormat(pattern = "yyyy-MM-dd")
        private LocalDate dataPrevista;

        // Getters e Setters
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
    }

    /**
     * Editar
     * Payload recebido ao editar cofrinho existente.
     * Todos os campos são opcionais (apenas os fornecidos são atualizados).
     */
    public static class Editar implements Serializable {
        private static final long serialVersionUID = 1L;

        private String nome;
        private String descricao;

        @DecimalMin(value = "0.01", message = "Valor alvo deve ser maior que zero")
        private BigDecimal valorAlvo;

        @JsonFormat(pattern = "yyyy-MM-dd")
        private LocalDate dataPrevista;

        // Getters e Setters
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
    }

    /**
     * Listar
     * Payload retornado ao listar cofrinhos (GET).
     * Inclui campos derivados: saldoAtual, percentualProgresso.
     */
    public static class Listar implements Serializable {
        private static final long serialVersionUID = 1L;

        private Long id;
        private String nome;
        private String descricao;
        private BigDecimal valorAlvo;

        @JsonFormat(pattern = "yyyy-MM-dd")
        private LocalDate dataPrevista;

        private String status;

        // Campos derivados (calculados, nunca persistidos)
        private BigDecimal saldoAtual;
        private Double percentualProgresso;

        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDate dtCriacao;

        // Getters e Setters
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

        public String getStatus() {
            return status;
        }

        public void setStatus(final String status) {
            this.status = status;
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

        public LocalDate getDtCriacao() {
            return dtCriacao;
        }

        public void setDtCriacao(final LocalDate dtCriacao) {
            this.dtCriacao = dtCriacao;
        }
    }
}
