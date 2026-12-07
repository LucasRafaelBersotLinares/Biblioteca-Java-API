package api.biblioteca.controllers;

import api.biblioteca.models.Livro;
import api.biblioteca.models.StatusLivro;
import api.biblioteca.models.TipoLivro;
import api.biblioteca.services.LivroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LivroController {
    public record CriarLivroRequest(Integer idObra, TipoLivro tipoLivro, StatusLivro statusLivro) {}
    public record AtualizarLivroRequest(Integer idLivro,Integer idObra, TipoLivro tipoLivro, StatusLivro statusLivro) {}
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
    public ResponseEntity<?> criarLivro(@Valid @RequestBody CriarLivroRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(livroService.salvar(request));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/livro/")
    public ResponseEntity<?> atualizarLivro(@Valid @RequestBody AtualizarLivroRequest request) {
        try {
            return ResponseEntity.ok(livroService.atualizar(request));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}