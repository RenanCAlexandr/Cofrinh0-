package br.com.cofrinh0.categoria;

import br.com.cofrinh0.comum.excecao.RecursoNaoEncontradoException;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiro;
import br.com.cofrinh0.espacofinanceiro.EspacoFinanceiroService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final EspacoFinanceiroService espacoFinanceiroService;

    public CategoriaService(final CategoriaRepository categoriaRepository,
                            final EspacoFinanceiroService espacoFinanceiroService) {
        this.categoriaRepository = categoriaRepository;
        this.espacoFinanceiroService = espacoFinanceiroService;
    }

    @Transactional
    public Categoria criar(final Long espacoId, final CategoriaRepresentation.Criar representation) {
        final EspacoFinanceiro espaco = espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);

        final Categoria categoria = Categoria.builder()
                .espacoFinanceiro(espaco)
                .nome(representation.getNome())
                .tipo(representation.getTipo())
                .build();

        return categoriaRepository.save(categoria);
    }

    @Transactional
    public Categoria editar(final Long espacoId, final Long categoriaId, final CategoriaRepresentation.Editar representation) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        final Categoria categoria = buscarCategoria(categoriaId);
        categoria.alterarNome(representation.getNome());
        categoria.alterarTipo(representation.getTipo());
        categoria.setAtivo(representation.getAtivo());
        return categoriaRepository.save(categoria);
    }

    @Transactional
    public void desativar(final Long espacoId, final Long categoriaId) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        final Categoria categoria = buscarCategoria(categoriaId);
        categoria.desativar();
        categoriaRepository.save(categoria);
    }

    @Transactional(readOnly = true)
    public List<Categoria> listar(final Long espacoId) {
        espacoFinanceiroService.buscarEspacoDoUsuario(espacoId);
        return categoriaRepository.findByEspacoFinanceiroIdAndAtivoTrueOrdered(espacoId);
    }

    private Categoria buscarCategoria(final Long categoriaId) {
        return categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));
    }
}
