package br.com.cofrinh0.autenticacao;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JwtFiltroAutenticacao extends OncePerRequestFilter {

    private static final String HEADER_AUTHORIZATION = "Authorization";
    private static final String PREFIXO_BEARER = "Bearer ";

    private final JwtUtil jwtUtil;
    private final UsuarioDetalhesService usuarioDetalhesService;

    public JwtFiltroAutenticacao(final JwtUtil jwtUtil, final UsuarioDetalhesService usuarioDetalhesService) {
        this.jwtUtil = jwtUtil;
        this.usuarioDetalhesService = usuarioDetalhesService;
    }

    @Override
    protected void doFilterInternal(final HttpServletRequest request,
                                    final HttpServletResponse response,
                                    final FilterChain filterChain) throws ServletException, IOException {
        final String headerAutorizacao = request.getHeader(HEADER_AUTHORIZATION);

        if (headerAutorizacao != null && headerAutorizacao.startsWith(PREFIXO_BEARER)) {
            final String token = headerAutorizacao.substring(PREFIXO_BEARER.length());

            if (jwtUtil.validarToken(token)) {
                final String email = jwtUtil.extrairEmail(token);
                final UserDetails userDetails = usuarioDetalhesService.loadUserByUsername(email);

                final UsernamePasswordAuthenticationToken autenticacao =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                autenticacao.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(autenticacao);
            }
        }

        filterChain.doFilter(request, response);
    }
}
