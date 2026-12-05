package api.biblioteca.services;

import api.biblioteca.models.Obra;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ObraService {

    public ResponseEntity<Object> listarTodas() {
        return ResponseEntity.ok("Lista de todas as obras");
    }

    public ResponseEntity<Object> salvar(Obra obra) {
        return ResponseEntity.status(201).body("Obra cadastrada com sucesso: " + obra.getTitulo());
    }

    public ResponseEntity<Object> buscarPorId(Long id) {
        return ResponseEntity.ok("Obra encontrada para o ID: " + id);
    }

    public ResponseEntity<Object> atualizar(Obra obra) {
        return ResponseEntity.ok("Obra atualizada com sucesso: " + obra.getIdObra());
    }

    public ResponseEntity<Object> inativar(Long id) {
        return ResponseEntity.ok("Obra " + id + " inativada com sucesso");
    }
}