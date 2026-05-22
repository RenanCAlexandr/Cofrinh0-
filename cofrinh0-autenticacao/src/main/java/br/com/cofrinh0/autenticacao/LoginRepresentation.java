package br.com.cofrinh0.autenticacao;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;

public class LoginRepresentation {

    @NotEmpty
    @Email
    private String email;

    @NotEmpty
    private String senha;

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
