package api.biblioteca.services;

import api.biblioteca.controllers.FilaController.EntrarFilaRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class FilaLocacaoService {

    public ResponseEntity<Object> listarPorObra(Long idObra) {
        return ResponseEntity.ok("Fila de espera para a Obra ID: " + idObra);
    }

    public ResponseEntity<Object> listarPorUsuario(Long idUsuario) {
        return ResponseEntity.ok("Fila de espera associada ao Usuário ID: " + idUsuario);
    }

    public ResponseEntity<Object> entrarFilaPorLivro(Long idLivro, EntrarFilaRequest request) {
        return ResponseEntity.status(201).body("Usuário " + request.idCliente() + " inserido na fila para o Livro ID: " + idLivro);
    }
}