package api.biblioteca.controllers;

import api.biblioteca.models.FilaLocacao;
import api.biblioteca.models.Livro;
import api.biblioteca.models.Locacao;
import api.biblioteca.models.Obra;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ObraController {

    @GetMapping("/obras")
    public ResponseEntity<List<Obra>> listarObras() {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @PostMapping("/obra/")
    public ResponseEntity<Obra> criarObra(@RequestBody Obra obra) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @GetMapping("/obra/{id}")
    public ResponseEntity<Obra> buscarObraPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @PutMapping("/obra/")
    public ResponseEntity<Obra> atualizarObra(@RequestBody Obra obra) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @GetMapping("/obra/fila/{id}")
    public ResponseEntity<List<FilaLocacao>> listarFilaDaObra(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @GetMapping("/obra/locacao/{id}")
    public ResponseEntity<List<Locacao>> listarLocacoesDaObra(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @PutMapping("/obra/inativar/{id}")
    public ResponseEntity<Obra> inativarObra(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @GetMapping("/obra/livro/{id}")
    public ResponseEntity<List<Livro>> listarLivrosDaObra(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }
}