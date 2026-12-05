package api.biblioteca.services;

import api.biblioteca.models.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    public ResponseEntity<Object> cadastrar(Usuario usuario) {
        return ResponseEntity.status(201).body("Usuário cadastrado com sucesso: " + usuario.getNome());
    }

    public ResponseEntity<Object> buscarPorId(int id) {
        return ResponseEntity.ok("Perfil do usuário ID: " + id);
    }

    public ResponseEntity<Object> atualizarPerfil(int id, Usuario request) {
        return ResponseEntity.ok("Perfil do usuário ");
    }

    public ResponseEntity<Object> desativarPerfil(int id) {
        return ResponseEntity.ok("Perfil do usuário " + id + " desativado com sucesso");
    }
}