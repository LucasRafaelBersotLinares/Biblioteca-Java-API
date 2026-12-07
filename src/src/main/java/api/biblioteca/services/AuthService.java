package api.biblioteca.services;

import api.biblioteca.models.Usuario;
import api.biblioteca.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public String login(String email, String senha) {
        Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Email ou senha incorretos."));

        if (!usuario.getSenha().equals(senha)) {
            throw new RuntimeException("Email ou senha incorretos.");
        }

        if (!usuario.isAtivo()) {
            throw new RuntimeException("Usuario desativado.");
        }

        String token = UUID.randomUUID().toString();
        usuario.setToken(token);
        usuarioRepository.save(usuario);
        return token;
    }

    public void logout(String token) {
        Usuario usuario = usuarioRepository.findByToken(token).orElseThrow(() -> new RuntimeException("Token inválido."));
        usuario.setToken(null);
        usuarioRepository.save(usuario);
    }
}

