package br.com.cofrinh0.conta;

/**
 * Tipos de contas financeiras suportadas no sistema
 */
public enum TipoContaFinanceira {
    CORRENTE("Conta Corrente"),
    POUPANCA("Conta Poupança"),
    CARTEIRA("Carteira"),
    INVESTIMENTO("Investimento"),
    CREDITO("Crédito");

    private final String descricao;

    TipoContaFinanceira(final String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
