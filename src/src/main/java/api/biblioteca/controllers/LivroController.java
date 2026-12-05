package api.biblioteca.controllers;

import api.biblioteca.models.Livro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LivroController {

    @GetMapping("/livros")
    public ResponseEntity<List<Livro>> listarLivros() {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @GetMapping("/livro/{id}")
    public ResponseEntity<Livro> buscarLivroPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @PostMapping("/livro/")
    public ResponseEntity<Livro> criarLivro(@RequestBody Livro livro) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @PutMapping("/livro/")
    public ResponseEntity<Livro> atualizarLivro(@RequestBody Livro livro) {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }
}