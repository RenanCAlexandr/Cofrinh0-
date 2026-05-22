package br.com.cofrinh0.dashboard;

import java.math.BigDecimal;
import java.util.List;

public class DashboardRepresentation {

    private final BigDecimal receitasMes;
    private final BigDecimal despesasMes;
    private final BigDecimal saldoAtual;
    private final BigDecimal economiaMes;
    private final List<GastoPorCategoria> gastosPorCategoria;
    private final List<EvolucaoMensal> evolucaoMensal;
    private final List<String> insights;

    private DashboardRepresentation(final Builder builder) {
        this.receitasMes = builder.receitasMes;
        this.despesasMes = builder.despesasMes;
        this.saldoAtual = builder.saldoAtual;
        this.economiaMes = builder.economiaMes;
        this.gastosPorCategoria = builder.gastosPorCategoria;
        this.evolucaoMensal = builder.evolucaoMensal;
        this.insights = builder.insights;
    }

    public BigDecimal getReceitasMes() {
        return receitasMes;
    }

    public BigDecimal getDespesasMes() {
        return despesasMes;
    }

    public BigDecimal getSaldoAtual() {
        return saldoAtual;
    }

    public BigDecimal getEconomiaMes() {
        return economiaMes;
    }

    public List<GastoPorCategoria> getGastosPorCategoria() {
        return gastosPorCategoria;
    }

    public List<EvolucaoMensal> getEvolucaoMensal() {
        return evolucaoMensal;
    }

    public List<String> getInsights() {
        return insights;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class GastoPorCategoria {

        private final String categoria;
        private final BigDecimal valor;
        private final BigDecimal percentual;

        public GastoPorCategoria(final String categoria, final BigDecimal valor, final BigDecimal percentual) {
            this.categoria = categoria;
            this.valor = valor;
            this.percentual = percentual;
        }

        public String getCategoria() {
            return categoria;
        }

        public BigDecimal getValor() {
            return valor;
        }

        public BigDecimal getPercentual() {
            return percentual;
        }
    }

    public static class EvolucaoMensal {

        private final int mes;
        private final int ano;
        private final BigDecimal receitas;
        private final BigDecimal despesas;
        private final BigDecimal saldo;

        public EvolucaoMensal(final int mes, final int ano, final BigDecimal receitas,
                              final BigDecimal despesas, final BigDecimal saldo) {
            this.mes = mes;
            this.ano = ano;
            this.receitas = receitas;
            this.despesas = despesas;
            this.saldo = saldo;
        }

        public int getMes() {
            return mes;
        }

        public int getAno() {
            return ano;
        }

        public BigDecimal getReceitas() {
            return receitas;
        }

        public BigDecimal getDespesas() {
            return despesas;
        }

        public BigDecimal getSaldo() {
            return saldo;
        }
    }

    public static class Builder {

        private BigDecimal receitasMes;
        private BigDecimal despesasMes;
        private BigDecimal saldoAtual;
        private BigDecimal economiaMes;
        private List<GastoPorCategoria> gastosPorCategoria;
        private List<EvolucaoMensal> evolucaoMensal;
        private List<String> insights;

        public Builder receitasMes(final BigDecimal receitasMes) {
            this.receitasMes = receitasMes;
            return this;
        }

        public Builder despesasMes(final BigDecimal despesasMes) {
            this.despesasMes = despesasMes;
            return this;
        }

        public Builder saldoAtual(final BigDecimal saldoAtual) {
            this.saldoAtual = saldoAtual;
            return this;
        }

        public Builder economiaMes(final BigDecimal economiaMes) {
            this.economiaMes = economiaMes;
            return this;
        }

        public Builder gastosPorCategoria(final List<GastoPorCategoria> gastosPorCategoria) {
            this.gastosPorCategoria = gastosPorCategoria;
            return this;
        }

        public Builder evolucaoMensal(final List<EvolucaoMensal> evolucaoMensal) {
            this.evolucaoMensal = evolucaoMensal;
            return this;
        }

        public Builder insights(final List<String> insights) {
            this.insights = insights;
            return this;
        }

        public DashboardRepresentation build() {
            return new DashboardRepresentation(this);
        }
    }
}
