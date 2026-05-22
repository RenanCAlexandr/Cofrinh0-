package br.com.cofrinh0.usuario;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

public class CadastroUsuarioRepresentation {

    @NotEmpty
    @Size(max = 150)
    private String nome;

    @NotEmpty
    @Email
    @Size(max = 200)
    private String email;

    @NotEmpty
    @Size(min = 6, max = 100)
    private String senha;

    public String getNome() {
        return nome;
    }

    public void setNome(final String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(final String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(final String senha) {
        this.senha = senha;
    }
}
