package br.com.cofrinh0.espacofinanceiro;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class ConviteController {

    private final ConviteService conviteService;

    public ConviteController(final ConviteService conviteService) {
        this.conviteService = conviteService;
    }

    @PostMapping("/espacos-financeiros/{espacoId}/convites")
    public ResponseEntity<ConviteRepresentation> enviarConvite(
            @PathVariable final Long espacoId,
            @Valid @RequestBody final ConviteRepresentation.Criar representation) {
        final Convite convite = conviteService.enviarConvite(espacoId, representation);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ConviteRepresentation(convite));
    }

    @GetMapping("/espacos-financeiros/{espacoId}/convites")
    public ResponseEntity<List<ConviteRepresentation>> listarConvitesDoEspaco(@PathVariable final Long espacoId) {
        final List<ConviteRepresentation> convites = conviteService.listarConvitesDoEspaco(espacoId).stream()
                .map(ConviteRepresentation::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(convites);
    }

    @GetMapping("/convites/pendentes")
    public ResponseEntity<List<ConviteRepresentation>> listarConvitesPendentes() {
        final List<ConviteRepresentation> convites = conviteService.listarConvitesPendentes().stream()
                .map(ConviteRepresentation::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(convites);
    }

    @PutMapping("/convites/{conviteId}/aceitar")
    public ResponseEntity<Void> aceitar(@PathVariable final Long conviteId) {
        conviteService.aceitarConvite(conviteId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/convites/{conviteId}/recusar")
    public ResponseEntity<Void> recusar(@PathVariable final Long conviteId) {
        conviteService.recusarConvite(conviteId);
        return ResponseEntity.ok().build();
    }
}
