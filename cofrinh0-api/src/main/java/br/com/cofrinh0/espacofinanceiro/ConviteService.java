package br.com.cofrinh0.espacofinanceiro;

import br.com.cofrinh0.autenticacao.UsuarioAutenticadoUtil;
import br.com.cofrinh0.comum.excecao.NegocioException;
import br.com.cofrinh0.comum.excecao.RecursoNaoEncontradoException;
import br.com.cofrinh0.usuario.Usuario;
import br.com.cofrinh0.usuario.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ConviteService {

    private final ConviteRepository conviteRepository;
    private final ParticipanteRepository participanteRepository;
    private final EspacoFinanceiroService espacoFinanceiroService;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioAutenticadoUtil usuarioAutenticadoUtil;

    public ConviteService(final ConviteRepository conviteRepository,
                          final ParticipanteRepository participanteRepository,
                          final EspacoFinanceiroService espacoFinanceiroService,
                          final UsuarioRepository usuarioRepository,
                          final UsuarioAutenticadoUtil usuarioAutenticadoUtil) {
        this.conviteRepository = conviteRepository;
        this.participanteRepository = participanteRepository;
        this.espacoFinanceiroService = espacoFinanceiroService;
        this.usuarioRepository = usuarioRepository;
        this.usuarioAutenticadoUtil = usuarioAutenticadoUtil;
    }

    @Transactional
    public Convite enviarConvite(final Long espacoId, final ConviteRepresentation.Criar representation) {
        final EspacoFinanceiro espaco = espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        validarAutoConvite(representation.getEmail());
        validarUsuarioExiste(representation.getEmail());
        validarConviteDuplicado(espaco, representation.getEmail());

        final Convite convite = Convite.builder()
                .espacoFinanceiro(espaco)
                .emailConvidado(representation.getEmail())
                .build();

        return conviteRepository.save(convite);
    }

    @Transactional
    public void aceitarConvite(final Long conviteId) {
        final Usuario usuarioAutenticado = usuarioAutenticadoUtil.getUsuarioAutenticado();
        final Convite convite = buscarConvite(conviteId);

        validarConvitePertenceAoUsuario(convite, usuarioAutenticado);

        convite.aceitar();
        conviteRepository.save(convite);

        final Participante participante = Participante.builder()
                .usuario(usuarioAutenticado)
                .espacoFinanceiro(convite.getEspacoFinanceiro())
                .papel(PapelParticipante.MEMBRO)
                .build();

        participanteRepository.save(participante);
    }

    @Transactional
    public void recusarConvite(final Long conviteId) {
        final Usuario usuarioAutenticado = usuarioAutenticadoUtil.getUsuarioAutenticado();
        final Convite convite = buscarConvite(conviteId);

        validarConvitePertenceAoUsuario(convite, usuarioAutenticado);

        convite.recusar();
        conviteRepository.save(convite);
    }

    @Transactional(readOnly = true)
    public List<Convite> listarConvitesPendentes() {
        final Usuario usuarioAutenticado = usuarioAutenticadoUtil.getUsuarioAutenticado();
        return conviteRepository.findByEmailConvidadoAndStatus(
                usuarioAutenticado.getEmail(), StatusConvite.PENDENTE);
    }

    @Transactional(readOnly = true)
    public List<Convite> listarConvitesDoEspaco(final Long espacoId) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        return conviteRepository.findByEspacoFinanceiroId(espacoId);
    }

    private void validarAutoConvite(final String email) {
        final Usuario usuarioAutenticado = usuarioAutenticadoUtil.getUsuarioAutenticado();
        if (usuarioAutenticado.getEmail().equalsIgnoreCase(email)) {
            throw new NegocioException("Não é possível enviar um convite para si mesmo");
        }
    }

    private void validarUsuarioExiste(final String email) {
        if (!usuarioRepository.existsByEmail(email)) {
            throw new NegocioException("Não existe um usuário cadastrado com o e-mail informado");
        }
    }

    private void validarConviteDuplicado(final EspacoFinanceiro espaco, final String email) {
        if (conviteRepository.existsByEspacoFinanceiroAndEmailConvidadoAndStatus(
                espaco, email, StatusConvite.PENDENTE)) {
            throw new NegocioException("Já existe um convite pendente para este e-mail neste espaço");
        }
    }

    private void validarConvitePertenceAoUsuario(final Convite convite, final Usuario usuario) {
        if (!convite.getEmailConvidado().equals(usuario.getEmail())) {
            throw new NegocioException("Este convite não pertence ao usuário autenticado");
        }
    }

    private Convite buscarConvite(final Long conviteId) {
        return conviteRepository.findById(conviteId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Convite não encontrado"));
    }
}
