package api.biblioteca.services;

import api.biblioteca.models.FilaLocacao;
import api.biblioteca.models.Locacao;
import api.biblioteca.models.Usuario;
import api.biblioteca.repositories.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrar(@Valid Usuario usuario) {
        if(usuarioRepository.existsByEmail(usuario.getEmail())){
            throw new IllegalArgumentException("Ja existe um usuario cadastrado com esse email.");
        }
        return usuarioRepository.save(usuario);
    }

    public Usuario buscarPorId(int id) {
        return usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuario com este ID nao existe."));
    }

    public Usuario atualizarPerfil(int id,Usuario request) throws IllegalArgumentException {
        Usuario user = buscarPorId(id);

        if(!user.getEmail().equals(request.getEmail()) && usuarioRepository.existsByEmail(request.getEmail())){
            throw new IllegalArgumentException("Ja existe um usuario com este email.");
        }

        user.setEmail(request.getEmail());
        user.setNome(request.getNome());
        return usuarioRepository.save(user);
    }

    public Usuario desativarPerfil(int id) {
        Usuario user = buscarPorId(id);
        user.setAtivo(false);
        return usuarioRepository.save(user);
    }
    @Transactional(readOnly = true)
    public List<Locacao> listarLocacoesPorUsuario(int id){
        Usuario user = buscarPorId(id);
        return user.getLocacoes();
    }

    @Transactional(readOnly = true)
    public List<FilaLocacao> listarFilaPorUsuario(int id){
        Usuario user = buscarPorId(id);
        return user.getFilasReserva();
    }
}