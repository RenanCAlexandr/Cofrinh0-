package br.com.cofrinh0.dashboard;

import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiroService;
import br.com.cofrinh0.movimentacao.MovimentacaoRepository;
import br.com.cofrinh0.movimentacao.TipoMovimentacao;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class DashboardService {

    private static final BigDecimal PERCENTUAL_AUMENTO_ALERTA = new BigDecimal("20");

    private final MovimentacaoRepository movimentacaoRepository;
    private final EspacoFinanceiroService espacoFinanceiroService;
    private final EntityManager entityManager;

    public DashboardService(final MovimentacaoRepository movimentacaoRepository,
                            final EspacoFinanceiroService espacoFinanceiroService,
                            final EntityManager entityManager) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.espacoFinanceiroService = espacoFinanceiroService;
        this.entityManager = entityManager;
    }

    @Transactional(readOnly = true)
    public DashboardRepresentation gerarDashboard(final Long espacoId, final LocalDate dtInicioParam, final LocalDate dtFimParam) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        final LocalDate hoje = LocalDate.now();
        final LocalDate inicioMes = dtInicioParam != null ? dtInicioParam : hoje.withDayOfMonth(1);
        final LocalDate fimMes = dtFimParam != null ? dtFimParam : hoje.withDayOfMonth(hoje.lengthOfMonth());

        final BigDecimal receitasMes = movimentacaoRepository.somarPorTipoEPeriodo(
                espacoId, TipoMovimentacao.ENTRADA, inicioMes, fimMes);
        final BigDecimal despesasMes = movimentacaoRepository.somarPorTipoEPeriodo(
                espacoId, TipoMovimentacao.SAIDA, inicioMes, fimMes);
        final BigDecimal saldoAtual = receitasMes.subtract(despesasMes);
        final BigDecimal economiaMes = receitasMes.subtract(despesasMes);

        final List<DashboardRepresentation.GastoPorCategoria> gastosPorCategoria =
                calcularGastosPorCategoria(espacoId, inicioMes, fimMes, despesasMes);

        final List<DashboardRepresentation.EvolucaoMensal> evolucaoMensal =
                calcularEvolucaoMensal(espacoId, 6, inicioMes);

        final List<String> insights = gerarInsights(espacoId, receitasMes, despesasMes, inicioMes);

        return DashboardRepresentation.builder()
                .receitasMes(receitasMes)
                .despesasMes(despesasMes)
                .saldoAtual(saldoAtual)
                .economiaMes(economiaMes)
                .gastosPorCategoria(gastosPorCategoria)
                .evolucaoMensal(evolucaoMensal)
                .insights(insights)
                .build();
    }

    @SuppressWarnings("unchecked")
    private List<DashboardRepresentation.GastoPorCategoria> calcularGastosPorCategoria(
            final Long espacoId, final LocalDate dtInicio, final LocalDate dtFim, final BigDecimal totalDespesas) {

        final Query query = entityManager.createQuery(
                "SELECT m.categoria.nome, SUM(m.valor) " +
                        "FROM Movimentacao m " +
                        "WHERE m.espacoFinanceiro.id = :espacoId " +
                        "AND m.tipo = :tipo " +
                        "AND m.dtMovimentacao >= :dtInicio " +
                        "AND m.dtMovimentacao <= :dtFim " +
                        "GROUP BY m.categoria.nome " +
                        "ORDER BY SUM(m.valor) DESC");

        query.setParameter("espacoId", espacoId);
        query.setParameter("tipo", TipoMovimentacao.SAIDA);
        query.setParameter("dtInicio", dtInicio);
        query.setParameter("dtFim", dtFim);

        final List<Object[]> resultados = query.getResultList();
        final List<DashboardRepresentation.GastoPorCategoria> gastos = new ArrayList<>();

        for (final Object[] resultado : resultados) {
            final String categoria = (String) resultado[0];
            final BigDecimal valor = (BigDecimal) resultado[1];
            final BigDecimal percentual = totalDespesas.compareTo(BigDecimal.ZERO) > 0
                    ? valor.multiply(new BigDecimal("100")).divide(totalDespesas, 2, RoundingMode.HALF_UP)
                    : BigDecimal.ZERO;
            gastos.add(new DashboardRepresentation.GastoPorCategoria(categoria, valor, percentual));
        }

        return gastos;
    }

    private List<DashboardRepresentation.EvolucaoMensal> calcularEvolucaoMensal(final Long espacoId, final int meses, final LocalDate mesReferente) {
        final List<DashboardRepresentation.EvolucaoMensal> evolucao = new ArrayList<>();

        for (int i = meses - 1; i >= 0; i--) {
            final LocalDate mesReferencia = mesReferente.minusMonths(i);
            final LocalDate inicioMes = mesReferencia.withDayOfMonth(1);
            final LocalDate fimMes = mesReferencia.withDayOfMonth(mesReferencia.lengthOfMonth());

            final BigDecimal receitas = movimentacaoRepository.somarPorTipoEPeriodo(
                    espacoId, TipoMovimentacao.ENTRADA, inicioMes, fimMes);
            final BigDecimal despesas = movimentacaoRepository.somarPorTipoEPeriodo(
                    espacoId, TipoMovimentacao.SAIDA, inicioMes, fimMes);
            final BigDecimal saldo = receitas.subtract(despesas);

            evolucao.add(new DashboardRepresentation.EvolucaoMensal(
                    mesReferencia.getMonthValue(), mesReferencia.getYear(), receitas, despesas, saldo));
        }

        return evolucao;
    }

    private List<String> gerarInsights(final Long espacoId, final BigDecimal receitasAtual,
                                        final BigDecimal despesasAtual, final LocalDate inicioMes) {
        final List<String> insights = new ArrayList<>();

        final LocalDate inicioMesAnterior = inicioMes.minusMonths(1).withDayOfMonth(1);
        final LocalDate fimMesAnterior = inicioMesAnterior.withDayOfMonth(
                inicioMesAnterior.lengthOfMonth());

        final BigDecimal receitasAnterior = movimentacaoRepository.somarPorTipoEPeriodo(
                espacoId, TipoMovimentacao.ENTRADA, inicioMesAnterior, fimMesAnterior);
        final BigDecimal despesasAnterior = movimentacaoRepository.somarPorTipoEPeriodo(
                espacoId, TipoMovimentacao.SAIDA, inicioMesAnterior, fimMesAnterior);

        if (despesasAnterior.compareTo(BigDecimal.ZERO) > 0) {
            final BigDecimal aumentoDespesas = despesasAtual.subtract(despesasAnterior)
                    .multiply(new BigDecimal("100"))
                    .divide(despesasAnterior, 2, RoundingMode.HALF_UP);

            if (aumentoDespesas.compareTo(PERCENTUAL_AUMENTO_ALERTA) > 0) {
                insights.add("Seus gastos aumentaram " + aumentoDespesas.setScale(0, RoundingMode.HALF_UP)
                        + "% em relação ao mês anterior.");
            }
        }

        final BigDecimal economiaAtual = receitasAtual.subtract(despesasAtual);
        final BigDecimal economiaAnterior = receitasAnterior.subtract(despesasAnterior);

        if (economiaAtual.compareTo(economiaAnterior) < 0 && economiaAnterior.compareTo(BigDecimal.ZERO) > 0) {
            insights.add("Sua economia reduziu em relação ao mês anterior.");
        }

        if (despesasAtual.compareTo(receitasAtual) > 0) {
            insights.add("Atenção: suas despesas estão maiores que suas receitas neste mês.");
        }

        if (insights.isEmpty()) {
            insights.add("Parabéns! Suas finanças estão equilibradas neste mês.");
        }

        return insights;
    }
}
