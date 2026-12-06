package api.biblioteca.services;

import api.biblioteca.models.Usuario;
import api.biblioteca.repositories.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrar( @Valid Usuario usuario) {
        if(usuarioRepository.existsByEmail(usuario.getEmail())){
            throw new IllegalArgumentException("Ja existe um usuario cadastrado com esse email.");
        }
        return usuarioRepository.save(usuario);
    }

    public Usuario buscarPorId(int id) {
        return usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuaario com este ID nao existe."));
    }

    public Usuario atualizarPerfil(int id, Usuario request) {


        return null;
    }

    public Usuario desativarPerfil(int id) {



        return null;
    }
}