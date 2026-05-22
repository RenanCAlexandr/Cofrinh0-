package br.com.cofrinh0.autenticacao;

public class TokenRepresentation {

    private final String token;
    private final String tipo;

    public TokenRepresentation(final String token) {
        this.token = token;
        this.tipo = "Bearer";
    }

    public String getToken() {
        return token;
    }

    public String getTipo() {
        return tipo;
    }
}
