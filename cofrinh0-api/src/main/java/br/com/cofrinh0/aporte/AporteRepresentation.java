package br.com.cofrinh0.aporte;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * AporteRepresentation
 * 
 * DTOs para transferência de dados de Aporte entre frontend e backend.
 * Cada classe interna representa um contexto específico (criar, listar).
 */
public class AporteRepresentation {

    /**
     * Criar
     * Payload recebido ao criar novo aporte para um cofrinho.
     * 
     * Validações:
     * - valor: obrigatório, > 0 (RN013)
     * - dataAporte: obrigatório, não pode ser no futuro (RN014)
     * 
     * Nota: O campo "responsavel" é preenchido automaticamente do usuário autenticado.
     */
    public static class Criar implements Serializable {
        private static final long serialVersionUID = 1L;

        @NotNull(message = "Valor é obrigatório")
        @DecimalMin(value = "0.01", message = "Valor deve ser maior que zero")
        private BigDecimal valor;

        @NotNull(message = "Data do aporte é obrigatória")
        @JsonFormat(pattern = "yyyy-MM-dd")
        private LocalDate dataAporte;

        private String descricao;

        // Getters e Setters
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

        public String getDescricao() {
            return descricao;
        }

        public void setDescricao(final String descricao) {
            this.descricao = descricao;
        }
    }

    /**
     * Listar
     * Payload retornado ao listar aportes de um cofrinho (GET).
     * Inclui informações do responsável e data de criação.
     */
    public static class Listar implements Serializable {
        private static final long serialVersionUID = 1L;

        private Long id;

        @DecimalMin(value = "0.01")
        private BigDecimal valor;

        @JsonFormat(pattern = "yyyy-MM-dd")
        private LocalDate dataAporte;

        private String responsavelNome;
        private Long responsavelId;

        private String descricao;

        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDate dtCriacao;

        // Getters e Setters
        public Long getId() {
            return id;
        }

        public void setId(final Long id) {
            this.id = id;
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

        public String getResponsavelNome() {
            return responsavelNome;
        }

        public void setResponsavelNome(final String responsavelNome) {
            this.responsavelNome = responsavelNome;
        }

        public Long getResponsavelId() {
            return responsavelId;
        }

        public void setResponsavelId(final Long responsavelId) {
            this.responsavelId = responsavelId;
        }

        public String getDescricao() {
            return descricao;
        }

        public void setDescricao(final String descricao) {
            this.descricao = descricao;
        }

        public LocalDate getDtCriacao() {
            return dtCriacao;
        }

        public void setDtCriacao(final LocalDate dtCriacao) {
            this.dtCriacao = dtCriacao;
        }
    }
}
