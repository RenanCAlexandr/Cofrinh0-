package br.com.cofrinh0.aporte;

import br.com.cofrinh0.comum.excecao.NegocioException;
import br.com.cofrinh0.comum.excecao.RecursoNaoEncontradoException;
import br.com.cofrinh0.cofrinho.Cofrinho;
import br.com.cofrinh0.cofrinho.CofrinhoRepository;
import br.com.cofrinh0.cofrinho.CofrinhoService;
import br.com.cofrinh0.usuario.Usuario;
import br.com.cofrinh0.usuario.UsuarioRepository;
import br.com.cofrinh0.autenticacao.UsuarioAutenticadoUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Service: Aporte
 * 
 * Lógica de negócio para gerenciamento de aportes (depósitos em cofrinhos).
 * 
 * Responsabilidades:
 * - CRUD de aportes
 * - Validações de negócio (RN013, RN014)
 * - Soft delete de aportes
 */
@Service
public class AporteService {

    private final AporteRepository aporteRepository;
    private final CofrinhoRepository cofrinhoRepository;
    private final CofrinhoService cofrinhoService;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioAutenticadoUtil usuarioAutenticadoUtil;

    public AporteService(final AporteRepository aporteRepository,
                         final CofrinhoRepository cofrinhoRepository,
                         final CofrinhoService cofrinhoService,
                         final UsuarioRepository usuarioRepository,
                         final UsuarioAutenticadoUtil usuarioAutenticadoUtil) {
        this.aporteRepository = aporteRepository;
        this.cofrinhoRepository = cofrinhoRepository;
        this.cofrinhoService = cofrinhoService;
        this.usuarioRepository = usuarioRepository;
        this.usuarioAutenticadoUtil = usuarioAutenticadoUtil;
    }

    /**
     * Cria um novo aporte para um cofrinho
     * 
     * Validações:
     * - Cofrinho existe e está ativo
     * - RN013: valor > 0
     * - RN014: dataAporte não pode ser no futuro
     */
    @Transactional
    public Aporte criar(final Long espacoId,
                        final Long cofrinhoId,
                        final BigDecimal valor,
                        final LocalDate dataAporte,
                        final String descricao) {
        
        // Validar cofrinho existe e pertence ao espaço
        if (!cofrinhoRepository.existsAtivoByIdAndEspacoId(cofrinhoId, espacoId)) {
            throw new RecursoNaoEncontradoException("Cofrinho não encontrado");
        }

        final Cofrinho cofrinho = cofrinhoRepository.findAtivoById(cofrinhoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cofrinho não encontrado"));

        // RN013: valor > 0
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new NegocioException("Valor do aporte deve ser maior que zero");
        }

        // RN014: dataAporte não pode ser no futuro
        if (dataAporte != null && dataAporte.isAfter(LocalDate.now())) {
            throw new NegocioException("Data do aporte não pode ser no futuro");
        }

        // Obter usuário autenticado como responsável
        final Usuario responsavel = usuarioAutenticadoUtil.getUsuarioAutenticado();

        final Aporte aporte = Aporte.builder()
                .cofrinho(cofrinho)
                .valor(valor)
                .dataAporte(dataAporte != null ? dataAporte : LocalDate.now())
                .responsavel(responsavel)
                .descricao(descricao)
                .ativo(true)
                .build();

        return aporteRepository.save(aporte);
    }

    /**
     * Lista todos os aportes de um cofrinho, ordenados por data (DESC)
     * 
     * O cofrinho deve pertencer ao espaço e estar ativo
     */
    @Transactional(readOnly = true)
    public List<Aporte> listarPorCofrinho(final Long espacoId, final Long cofrinhoId) {
        // Validar cofrinho existe e pertence ao espaço
        if (!cofrinhoRepository.existsAtivoByIdAndEspacoId(cofrinhoId, espacoId)) {
            throw new RecursoNaoEncontradoException("Cofrinho não encontrado");
        }

        return aporteRepository.findByCofrinhoIdOrdenado(cofrinhoId);
    }

    /**
     * Calcula saldo total de um cofrinho (utilizado por CofrinhoService)
     * 
     * RN015: Saldo = SUM(aportes.valor)
     */
    @Transactional(readOnly = true)
    public BigDecimal calcularSaldoCofrinho(final Long cofrinhoId) {
        return aporteRepository.sumValorByCofrinhoId(cofrinhoId);
    }

    /**
     * Exclui (soft delete) um aporte
     */
    @Transactional
    public void excluir(final Long espacoId, final Long cofrinhoId, final Long aporteId) {
        // Validar cofrinho existe e pertence ao espaço
        if (!cofrinhoRepository.existsAtivoByIdAndEspacoId(cofrinhoId, espacoId)) {
            throw new RecursoNaoEncontradoException("Cofrinho não encontrado");
        }

        // Validar aporte existe e pertence ao cofrinho
        if (!aporteRepository.existsAtivoByIdAndCofrinhoId(aporteId, cofrinhoId)) {
            throw new RecursoNaoEncontradoException("Aporte não encontrado");
        }

        final Aporte aporte = aporteRepository.findById(aporteId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aporte não encontrado"));

        aporte.setAtivo(false);
        aporteRepository.save(aporte);
    }
}
