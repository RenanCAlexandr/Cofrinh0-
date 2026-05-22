package br.com.cofrinh0.autenticacao;

import br.com.cofrinh0.usuario.Usuario;
import br.com.cofrinh0.usuario.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class UsuarioAutenticadoUtil {

    private final UsuarioRepository usuarioRepository;

    public UsuarioAutenticadoUtil(final UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario getUsuarioAutenticado() {
        final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        final String email = authentication.getName();
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsuarioNaoAutenticadoException("Usuário autenticado não encontrado"));
    }

    public Long getUsuarioAutenticadoId() {
        return getUsuarioAutenticado().getId();
    }
}
