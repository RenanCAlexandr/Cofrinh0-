package br.com.cofrinh0.espacofinanceiro;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

public class CriarEspacoFinanceiroRepresentation {

    @NotEmpty
    @Size(max = 100)
    private String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(final String nome) {
        this.nome = nome;
    }
}
