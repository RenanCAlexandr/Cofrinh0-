package br.com.cofrinh0.movimentacao;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public class MovimentacaoRepresentation {

    private Long id;
    private String categoria;
    private Long categoriaId;
    private String responsavel;
    private BigDecimal valor;
    private String tipo;
    private LocalDate dtMovimentacao;
    private String descricao;

    public MovimentacaoRepresentation() {
    }

    public MovimentacaoRepresentation(final Movimentacao movimentacao) {
        this.id = movimentacao.getId();
        this.categoria = movimentacao.getCategoria().getNome();
        this.categoriaId = movimentacao.getCategoria().getId();
        this.responsavel = movimentacao.getResponsavel().getNome();
        this.valor = movimentacao.getValor();
        this.tipo = movimentacao.getTipo().name();
        this.dtMovimentacao = movimentacao.getDtMovimentacao();
        this.descricao = movimentacao.getDescricao();
    }

    public Long getId() {
        return id;
    }

    public String getCategoria() {
        return categoria;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDate getDtMovimentacao() {
        return dtMovimentacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public static class Criar {

        @NotNull
        private Long categoriaId;

        @NotNull
        private Long contaFinanceiraId;

        @NotNull
        @Positive
        private BigDecimal valor;

        @NotNull
        private TipoMovimentacao tipo;

        @NotNull
        private LocalDate dtMovimentacao;

        @Size(max = 500)
        private String descricao;

        public Long getCategoriaId() {
            return categoriaId;
        }

        public void setCategoriaId(final Long categoriaId) {
            this.categoriaId = categoriaId;
        }

        public Long getContaFinanceiraId() {
            return contaFinanceiraId;
        }

        public void setContaFinanceiraId(final Long contaFinanceiraId) {
            this.contaFinanceiraId = contaFinanceiraId;
        }

        public BigDecimal getValor() {
            return valor;
        }

        public void setValor(final BigDecimal valor) {
            this.valor = valor;
        }

        public TipoMovimentacao getTipo() {
            return tipo;
        }

        public void setTipo(final TipoMovimentacao tipo) {
            this.tipo = tipo;
        }

        public LocalDate getDtMovimentacao() {
            return dtMovimentacao;
        }

        public void setDtMovimentacao(final LocalDate dtMovimentacao) {
            this.dtMovimentacao = dtMovimentacao;
        }

        public String getDescricao() {
            return descricao;
        }

        public void setDescricao(final String descricao) {
            this.descricao = descricao;
        }
    }

    public static class Filtro {

        private LocalDate dtInicio;
        private LocalDate dtFim;
        private Long categoriaId;
        private Long responsavelId;
        private TipoMovimentacao tipo;
        private BigDecimal valorMinimo;
        private BigDecimal valorMaximo;

        public LocalDate getDtInicio() {
            return dtInicio;
        }

        public void setDtInicio(final LocalDate dtInicio) {
            this.dtInicio = dtInicio;
        }

        public LocalDate getDtFim() {
            return dtFim;
        }

        public void setDtFim(final LocalDate dtFim) {
            this.dtFim = dtFim;
        }

        public Long getCategoriaId() {
            return categoriaId;
        }

        public void setCategoriaId(final Long categoriaId) {
            this.categoriaId = categoriaId;
        }

        public Long getResponsavelId() {
            return responsavelId;
        }

        public void setResponsavelId(final Long responsavelId) {
            this.responsavelId = responsavelId;
        }

        public TipoMovimentacao getTipo() {
            return tipo;
        }

        public void setTipo(final TipoMovimentacao tipo) {
            this.tipo = tipo;
        }

        public BigDecimal getValorMinimo() {
            return valorMinimo;
        }

        public void setValorMinimo(final BigDecimal valorMinimo) {
            this.valorMinimo = valorMinimo;
        }

        public BigDecimal getValorMaximo() {
            return valorMaximo;
        }

        public void setValorMaximo(final BigDecimal valorMaximo) {
            this.valorMaximo = valorMaximo;
        }
    }
}
