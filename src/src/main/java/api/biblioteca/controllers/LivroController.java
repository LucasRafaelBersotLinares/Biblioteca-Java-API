package api.biblioteca.controllers;

import api.biblioteca.models.StatusLivro;
import api.biblioteca.models.TipoLivro;
import api.biblioteca.services.AuthService;
import api.biblioteca.services.LivroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import api.biblioteca.models.Livro;
import api.biblioteca.models.Usuario;
import api.biblioteca.repositories.UsuarioRepository;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/api")
public class LivroController {
    public record CriarLivroRequest(Integer idObra, TipoLivro tipoLivro, StatusLivro statusLivro) {}
    public record AtualizarLivroRequest(Integer idLivro,Integer idObra, TipoLivro tipoLivro, StatusLivro statusLivro) {}
    private final LivroService livroService;
    private final AuthService authService;

    public LivroController(LivroService livroService, AuthService authService) {
        this.livroService = livroService;
        this.authService = authService;
    }

    @GetMapping("/livros")
    public ResponseEntity<?> listarLivros(@RequestHeader(value = "Authorization", required = false) String authorization) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            return ResponseEntity.ok(livroService.listarTodos());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/livro/{id}")
    public ResponseEntity<?> buscarLivroPorId(@RequestHeader(value = "Authorization", required = false) String authorization, @PathVariable Integer id) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            return ResponseEntity.ok(livroService.buscarPorId(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping("/livro/")
    public ResponseEntity<?> criarLivro(@RequestHeader(value = "Authorization", required = false) String authorization, @Valid @RequestBody CriarLivroRequest request) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        if (!authService.validarADM(authorization)){ return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Rota Administrativa."); }
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(livroService.salvar(request));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/livro/")
    public ResponseEntity<?> atualizarLivro(@RequestHeader(value = "Authorization", required = false) String authorization, @Valid @RequestBody AtualizarLivroRequest request) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        if (!authService.validarADM(authorization)){ return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Rota Administrativa."); }
        try {
            return ResponseEntity.ok(livroService.atualizar(request));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}