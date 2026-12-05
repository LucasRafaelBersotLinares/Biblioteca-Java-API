package api.biblioteca.controllers;

import api.biblioteca.models.Locacao;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AlocacaoController {

    public record AlocarRequest(Long idCliente, Long idLivro, String tipoAlocacao, String tipoRetirada) {}

    @GetMapping("/alocacoes")
    public ResponseEntity<List<Locacao>> listarAlocacoes() {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @GetMapping("/alocacao/{id}")
    public ResponseEntity<Locacao> buscarAlocacaoPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @PostMapping("/alocar")
    public ResponseEntity<Locacao> alocar(@RequestBody AlocarRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @PostMapping("/alocar/renovar")
    public ResponseEntity<Locacao> renovar(@RequestBody int id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @PostMapping("/alocar/devolver")
    public ResponseEntity<Locacao> devolver(@RequestBody int id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }
}