package api.biblioteca.controllers;

import api.biblioteca.models.FilaLocacao;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

public class FilaController {
    public record EntrarFilaRequest(Long idCliente, String tipoObra) {}

    @PostMapping("/fila/{idLivro}")
    public ResponseEntity<FilaLocacao> entrarFila(@PathVariable Long idLivro, @RequestBody EntrarFilaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }
}