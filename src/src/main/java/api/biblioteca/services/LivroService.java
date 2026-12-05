package api.biblioteca.services;

import api.biblioteca.models.Livro;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    public ResponseEntity<Object> listarTodos() {
        return ResponseEntity.ok("Lista de todos os exemplares de livros");
    }

    public ResponseEntity<Object> buscarPorId(Long id) {
        return ResponseEntity.ok("Exemplar do livro encontrado para o ID: " + id);
    }

    public ResponseEntity<Object> salvar(Livro livro) {
        return ResponseEntity.status(201).body("Exemplar de livro cadastrado com sucesso");
    }

    public ResponseEntity<Object> atualizar(Livro livro) {
        return ResponseEntity.ok("Exemplar do livro atualizado com sucesso");
    }

    public ResponseEntity<Object> listarPorObra(Long idObra) {
        return ResponseEntity.ok("Lista de exemplares (livros) associados à Obra: " + idObra);
    }
}