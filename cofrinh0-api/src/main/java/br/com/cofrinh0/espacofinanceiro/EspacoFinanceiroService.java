package br.com.cofrinh0.espacofinanceiro;

import br.com.cofrinh0.autenticacao.UsuarioAutenticadoUtil;
import br.com.cofrinh0.categoria.Categoria;
import br.com.cofrinh0.categoria.CategoriaRepository;
import br.com.cofrinh0.comum.excecao.NegocioException;
import br.com.cofrinh0.comum.excecao.RecursoNaoEncontradoException;
import br.com.cofrinh0.movimentacao.TipoMovimentacao;
import br.com.cofrinh0.usuario.Usuario;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EspacoFinanceiroService {

    private final EspacoFinanceiroRepository espacoFinanceiroRepository;
    private final ParticipanteRepository participanteRepository;
    private final CategoriaRepository categoriaRepository;
    private final UsuarioAutenticadoUtil usuarioAutenticadoUtil;

    public EspacoFinanceiroService(final EspacoFinanceiroRepository espacoFinanceiroRepository,
                                   final ParticipanteRepository participanteRepository,
                                   final CategoriaRepository categoriaRepository,
                                   final UsuarioAutenticadoUtil usuarioAutenticadoUtil) {
        this.espacoFinanceiroRepository = espacoFinanceiroRepository;
        this.participanteRepository = participanteRepository;
        this.categoriaRepository = categoriaRepository;
        this.usuarioAutenticadoUtil = usuarioAutenticadoUtil;
    }

    @Transactional
    public EspacoFinanceiro criar(final CriarEspacoFinanceiroRepresentation representation) {
        final Usuario usuarioAutenticado = usuarioAutenticadoUtil.getUsuarioAutenticado();

        final EspacoFinanceiro espaco = EspacoFinanceiro.builder()
                .nome(representation.getNome())
                .criador(usuarioAutenticado)
                .build();

        final EspacoFinanceiro espacoSalvo = espacoFinanceiroRepository.save(espaco);

        final Participante participante = Participante.builder()
                .usuario(usuarioAutenticado)
                .espacoFinanceiro(espacoSalvo)
                .papel(PapelParticipante.ADMIN)
                .build();

        participanteRepository.save(participante);

        criarCategoriasPadrao(espacoSalvo);

        return espacoSalvo;
    }

    @Transactional(readOnly = true)
    public List<EspacoFinanceiroRepresentation> listarEspacosDoUsuario() {
        final Long usuarioId = usuarioAutenticadoUtil.getUsuarioAutenticadoId();
        final List<Participante> participacoes = participanteRepository.buscarPorUsuarioId(usuarioId);

        return participacoes.stream()
                .map(p -> {
                    final List<Participante> participantes = participanteRepository
                            .buscarPorEspacoFinanceiroId(p.getEspacoFinanceiro().getId());
                    return new EspacoFinanceiroRepresentation(p.getEspacoFinanceiro(), participantes);
                })
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EspacoFinanceiro buscarEspacoDoUsuario(final Long espacoId) {
        final Usuario usuarioAutenticado = usuarioAutenticadoUtil.getUsuarioAutenticado();
        final EspacoFinanceiro espaco = espacoFinanceiroRepository.findById(espacoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Espaço financeiro não encontrado"));

        final boolean participante = participanteRepository
                .existsByUsuarioAndEspacoFinanceiro(usuarioAutenticado, espaco);

        if (!participante) {
            throw new NegocioException("Usuário não é participante deste espaço financeiro");
        }

        return espaco;
    }

    private void criarCategoriasPadrao(final EspacoFinanceiro espaco) {
        final List<String> categoriasEntrada = Arrays.asList(
                "Salário", "Freelance", "Investimentos", "Venda de Produtos",
                "Reembolso", "Benefícios", "Outras Receitas"
        );

        final List<String> categoriasSaida = Arrays.asList(
                "Alimentação", "Moradia", "Água", "Energia Elétrica",
                "Internet e Telefonia", "Transporte", "Combustível", "Saúde",
                "Educação", "Lazer", "Compras", "Vestuário", "Assinaturas",
                "Streaming", "Cartão de Crédito", "Impostos e Taxas", "Pets",
                "Viagens", "Presentes", "Manutenção", "Investimentos",
                "Seguros", "Outras Despesas"
        );

        categoriasEntrada.forEach(nome -> categoriaRepository.save(
                Categoria.builder()
                        .espacoFinanceiro(espaco)
                        .nome(nome)
                        .tipo(TipoMovimentacao.ENTRADA)
                        .build()
        ));

        categoriasSaida.forEach(nome -> categoriaRepository.save(
                Categoria.builder()
                        .espacoFinanceiro(espaco)
                        .nome(nome)
                        .tipo(TipoMovimentacao.SAIDA)
                        .build()
        ));
    }
}
