package br.com.cofrinh0.categoria;

import br.com.cofrinh0.movimentacao.TipoMovimentacao;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

public class CategoriaRepresentation {

    private Long id;
    private String nome;
    private String tipo;
    private Boolean ativo;

    public CategoriaRepresentation() {
    }

    public CategoriaRepresentation(final Categoria categoria) {
        this.id = categoria.getId();
        this.nome = categoria.getNome();
        this.tipo = categoria.getTipo() != null ? categoria.getTipo().name() : null;
        this.ativo = categoria.getAtivo();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public static class Criar {

        @NotEmpty
        @Size(max = 100)
        private String nome;

        private TipoMovimentacao tipo;

        public String getNome() {
            return nome;
        }

        public void setNome(final String nome) {
            this.nome = nome;
        }

        public TipoMovimentacao getTipo() {
            return tipo;
        }

        public void setTipo(final TipoMovimentacao tipo) {
            this.tipo = tipo;
        }
    }

    public static class Editar {

        @NotEmpty
        @Size(max = 100)
        private String nome;

        private TipoMovimentacao tipo;

        private Boolean ativo;

        public String getNome() {
            return nome;
        }

        public void setNome(final String nome) {
            this.nome = nome;
        }

        public TipoMovimentacao getTipo() {
            return tipo;
        }

        public void setTipo(final TipoMovimentacao tipo) {
            this.tipo = tipo;
        }

        public Boolean getAtivo() {
            return ativo;
        }

        public void setAtivo(final Boolean ativo) {
            this.ativo = ativo;
        }
    }
}
