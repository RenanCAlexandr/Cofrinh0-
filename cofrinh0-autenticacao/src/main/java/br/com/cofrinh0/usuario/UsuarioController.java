package br.com.cofrinh0.usuario;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(final UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioRepresentation> cadastrar(@Valid @RequestBody final CadastroUsuarioRepresentation representation) {
        final Usuario usuario = usuarioService.cadastrar(representation);
        return ResponseEntity.status(HttpStatus.CREATED).body(new UsuarioRepresentation(usuario));
    }
}
