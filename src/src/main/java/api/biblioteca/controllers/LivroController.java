package api.biblioteca.controllers;

import api.biblioteca.models.Livro;
import api.biblioteca.services.LivroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @GetMapping("/livros")
    public ResponseEntity<?> listarLivros() {
        try {
            return ResponseEntity.ok(livroService.listarTodos());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/livro/{id}")
    public ResponseEntity<?> buscarLivroPorId(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(livroService.buscarPorId(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping("/livro/")
    public ResponseEntity<?> criarLivro(@Valid @RequestBody Livro livro) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(livroService.salvar(livro));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/livro/")
    public ResponseEntity<?> atualizarLivro(@Valid @RequestBody Livro livro) {
        try {
            return ResponseEntity.ok(livroService.atualizar(livro));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}