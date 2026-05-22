package br.com.cofrinh0.usuario;

import br.com.cofrinh0.comum.entidade.EntidadeBase;
import br.com.cofrinh0.comum.entidade.EntityBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

@Entity
@Table(name = "usuarios")
@SequenceGenerator(name = "seq_usuarios", sequenceName = "seq_usuarios", allocationSize = 1)
public class Usuario extends EntidadeBase {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_usuarios")
    private Long id;

    @NotEmpty
    @Size(max = 150)
    @Column(name = "nome", nullable = false, length = 150)
    private String nome;

    @NotEmpty
    @Size(max = 200)
    @Column(name = "email", nullable = false, unique = true, length = 200)
    private String email;

    @NotEmpty
    @Column(name = "senha", nullable = false)
    private String senha;

    protected Usuario() {
    }

    private Usuario(final Builder builder) {
        this.nome = builder.nome;
        this.email = builder.email;
        this.senha = builder.senha;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends EntityBuilder<Usuario> {

        private String nome;
        private String email;
        private String senha;

        public Builder nome(final String nome) {
            this.nome = nome;
            return this;
        }

        public Builder email(final String email) {
            this.email = email;
            return this;
        }

        public Builder senha(final String senha) {
            this.senha = senha;
            return this;
        }

        @Override
        protected Usuario construir() {
            return new Usuario(this);
        }
    }
}
