package api.biblioteca.config;

import api.biblioteca.models.Usuario;
import api.biblioteca.repositories.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class TokenAuthFilter extends OncePerRequestFilter {
    private final UsuarioRepository usuarioRepository;
    public TokenAuthFilter(UsuarioRepository usuarioRepository) {this.usuarioRepository = usuarioRepository;}

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorization = request.getHeader("Authorization");

        if (authorization != null && authorization.startsWith("Bearer ")) {

            String token = authorization.substring(7);

            Usuario usuario = usuarioRepository.findByToken(token).orElse(null);

            if (usuario != null && usuario.isAtivo()) {
                var autenticacao = new UsernamePasswordAuthenticationToken(usuario.getEmail(), null, List.of());
                SecurityContextHolder.getContext().setAuthentication(autenticacao);
            }
        }
        filterChain.doFilter(request, response);
    }
}