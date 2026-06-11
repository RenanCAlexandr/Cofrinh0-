package br.com.cofrinh0.cartao;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class CartaoCreditoRepresentation {

    private Long id;
    private String nome;
    private BigDecimal limite;
    private Integer diaVencimento;
    private Integer diaFechamento;
    private String bandeira;
    private Boolean ativo;

    public CartaoCreditoRepresentation() {
    }

    public CartaoCreditoRepresentation(final CartaoCredito cartao) {
        this.id = cartao.getId();
        this.nome = cartao.getNome();
        this.limite = cartao.getLimite();
        this.diaVencimento = cartao.getDiaVencimento();
        this.diaFechamento = cartao.getDiaFechamento();
        this.bandeira = cartao.getBandeira();
        this.ativo = cartao.getAtivo();
    }

    public Long getId() {
        return id;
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

    public static class Criar {

        @NotEmpty
        @Size(max = 100)
        private String nome;

        @NotNull
        @Positive
        private BigDecimal limite;

        @NotNull
        @Min(1)
        @Max(31)
        private Integer diaVencimento;

        @NotNull
        @Min(1)
        @Max(31)
        private Integer diaFechamento;

        @Size(max = 50)
        private String bandeira;

        private Boolean ativo;

        public String getNome() {
            return nome;
        }

        public void setNome(final String nome) {
            this.nome = nome;
        }

        public BigDecimal getLimite() {
            return limite;
        }

        public void setLimite(final BigDecimal limite) {
            this.limite = limite;
        }

        public Integer getDiaVencimento() {
            return diaVencimento;
        }

        public void setDiaVencimento(final Integer diaVencimento) {
            this.diaVencimento = diaVencimento;
        }

        public Integer getDiaFechamento() {
            return diaFechamento;
        }

        public void setDiaFechamento(final Integer diaFechamento) {
            this.diaFechamento = diaFechamento;
        }

        public String getBandeira() {
            return bandeira;
        }

        public void setBandeira(final String bandeira) {
            this.bandeira = bandeira;
        }

        public Boolean getAtivo() {
            return ativo;
        }

        public void setAtivo(final Boolean ativo) {
            this.ativo = ativo;
        }
    }

    public static class CompraRepresentation {

        private Long id;
        private String categoria;
        private String responsavel;
        private BigDecimal valorTotal;
        private Integer quantidadeParcelas;
        private String descricao;
        private LocalDate dtCompra;

        public CompraRepresentation(final CompraCartao compra) {
            this.id = compra.getId();
            this.categoria = compra.getCategoria().getNome();
            this.responsavel = compra.getResponsavel().getNome();
            this.valorTotal = compra.getValorTotal();
            this.quantidadeParcelas = compra.getQuantidadeParcelas();
            this.descricao = compra.getDescricao();
            this.dtCompra = compra.getDtCompra();
        }

        public Long getId() {
            return id;
        }

        public String getCategoria() {
            return categoria;
        }

        public String getResponsavel() {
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
    }

    public static class CriarCompra {

        @NotNull
        private Long categoriaId;

        @NotNull
        @Positive
        private BigDecimal valor;

        @NotNull
        @Min(1)
        private Integer quantidadeParcelas;

        @Size(max = 500)
        private String descricao;

        @NotNull
        private LocalDate dtCompra;

        public Long getCategoriaId() {
            return categoriaId;
        }

        public void setCategoriaId(final Long categoriaId) {
            this.categoriaId = categoriaId;
        }

        public BigDecimal getValor() {
            return valor;
        }

        public void setValor(final BigDecimal valor) {
            this.valor = valor;
        }

        public Integer getQuantidadeParcelas() {
            return quantidadeParcelas;
        }

        public void setQuantidadeParcelas(final Integer quantidadeParcelas) {
            this.quantidadeParcelas = quantidadeParcelas;
        }

        public String getDescricao() {
            return descricao;
        }

        public void setDescricao(final String descricao) {
            this.descricao = descricao;
        }

        public LocalDate getDtCompra() {
            return dtCompra;
        }

        public void setDtCompra(final LocalDate dtCompra) {
            this.dtCompra = dtCompra;
        }
    }

    public static class FaturaRepresentation {

        private Long cartaoId;
        private String cartaoNome;
        private BigDecimal valorTotal;
        private LocalDate dtVencimento;
        private List<ParcelaRepresentation> parcelas;

        public FaturaRepresentation(final CartaoCredito cartao,
                                    final BigDecimal valorTotal,
                                    final LocalDate dtVencimento,
                                    final List<Parcela> parcelas) {
            this.cartaoId = cartao.getId();
            this.cartaoNome = cartao.getNome();
            this.valorTotal = valorTotal;
            this.dtVencimento = dtVencimento;
            this.parcelas = parcelas.stream()
                    .map(ParcelaRepresentation::new)
                    .collect(Collectors.toList());
        }

        public Long getCartaoId() {
            return cartaoId;
        }

        public String getCartaoNome() {
            return cartaoNome;
        }

        public BigDecimal getValorTotal() {
            return valorTotal;
        }

        public LocalDate getDtVencimento() {
            return dtVencimento;
        }

        public List<ParcelaRepresentation> getParcelas() {
            return parcelas;
        }
    }

    public static class ParcelaRepresentation {

        private Long id;
        private Long compraId;
        private Integer numeroParcela;
        private BigDecimal valor;
        private LocalDate dtVencimento;
        private String descricaoCompra;

        public ParcelaRepresentation(final Parcela parcela) {
            this.id = parcela.getId();
            this.compraId = parcela.getCompraCartao().getId();
            this.numeroParcela = parcela.getNumeroParcela();
            this.valor = parcela.getValor();
            this.dtVencimento = parcela.getDtVencimento();
            this.descricaoCompra = parcela.getCompraCartao().getDescricao();
        }

        public Long getId() {
            return id;
        }

        public Long getCompraId() {
            return compraId;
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

        public String getDescricaoCompra() {
            return descricaoCompra;
        }
    }
}
