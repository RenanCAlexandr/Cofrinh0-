package br.com.cofrinh0.usuario;

public class UsuarioRepresentation {

    private final Long id;
    private final String nome;
    private final String email;

    public UsuarioRepresentation(final Usuario usuario) {
        this.id = usuario.getId();
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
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
}
