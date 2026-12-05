package api.biblioteca.services;

import api.biblioteca.controllers.AlocacaoController.AlocarRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class LocacaoService {

    public ResponseEntity<Object> listarTodas() {
        return ResponseEntity.ok("Lista de todas as alocações/locações");
    }

    public ResponseEntity<Object> buscarPorId(Long id) {
        return ResponseEntity.ok("Locação encontrada para o ID: " + id);
    }

    public ResponseEntity<Object> listarPorObra(Long idObra) {
        return ResponseEntity.ok("Lista de locações vinculadas à Obra: " + idObra);
    }

    public ResponseEntity<Object> alocar(AlocarRequest request) {
        return ResponseEntity.status(201).body("Empréstimo/Locação realizada com sucesso para o cliente: " + request.idCliente());
    }

    public ResponseEntity<Object> renovar(int id) {
        return ResponseEntity.ok("Empréstimo  renovado com sucesso");
    }

    public ResponseEntity<Object> devolver(int ud) {
        return ResponseEntity.ok("Devolução do empréstimo registrada com sucesso");
    }
}