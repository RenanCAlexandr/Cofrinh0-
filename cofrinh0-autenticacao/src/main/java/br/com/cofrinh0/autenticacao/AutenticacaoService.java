package br.com.cofrinh0.autenticacao;

import br.com.cofrinh0.usuario.Usuario;
import br.com.cofrinh0.usuario.UsuarioRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;

    public AutenticacaoService(final AuthenticationManager authenticationManager,
                               final JwtUtil jwtUtil,
                               final UsuarioRepository usuarioRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.usuarioRepository = usuarioRepository;
    }

    public TokenRepresentation autenticar(final LoginRepresentation loginRepresentation) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRepresentation.getEmail(),
                        loginRepresentation.getSenha()
                )
        );

        final Usuario usuario = usuarioRepository.findByEmail(loginRepresentation.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        final String token = jwtUtil.gerarToken(usuario.getId(), usuario.getEmail());
        return new TokenRepresentation(token);
    }
}
