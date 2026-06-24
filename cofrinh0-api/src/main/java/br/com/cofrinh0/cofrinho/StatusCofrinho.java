package br.com.cofrinh0.cofrinho;

/**
 * Enum que representa os possíveis status de um Cofrinho
 * 
 * Status:
 * - ATIVO: Cofrinho em andamento, meta não alcançada
 * - ALCANCADO: Meta foi alcançada
 * - CANCELADO: Cofrinho foi cancelado
 */
public enum StatusCofrinho {
    ATIVO("Em andamento"),
    ALCANCADO("Meta alcançada"),
    CANCELADO("Cancelado");

    private final String descricao;

    StatusCofrinho(final String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
