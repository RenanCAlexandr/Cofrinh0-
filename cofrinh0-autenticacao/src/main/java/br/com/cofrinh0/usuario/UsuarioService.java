package br.com.cofrinh0.usuario;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(final UsuarioRepository usuarioRepository, final PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Usuario cadastrar(final CadastroUsuarioRepresentation representation) {
        validarEmailDuplicado(representation.getEmail());

        final Usuario usuario = Usuario.builder()
                .nome(representation.getNome())
                .email(representation.getEmail())
                .senha(passwordEncoder.encode(representation.getSenha()))
                .build();

        return usuarioRepository.save(usuario);
    }

    public Usuario buscarPorEmail(final String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado"));
    }

    private void validarEmailDuplicado(final String email) {
        if (usuarioRepository.existsByEmail(email)) {
            throw new EmailDuplicadoException("E-mail já cadastrado");
        }
    }
}
