package api.biblioteca.controllers;

import api.biblioteca.models.Locacao;
import api.biblioteca.models.Obra;
import api.biblioteca.models.TipoLivro;
import api.biblioteca.services.LocacaoService;
import api.biblioteca.services.NotificacaoService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import api.biblioteca.services.AuthService;

import java.util.List;

@RestController
public class AlocacaoController {

    private final LocacaoService locacaoService;
    private final  AuthService authService;

    public AlocacaoController(LocacaoService locacaoService, AuthService authService) {
        this.locacaoService = locacaoService;
        this.authService = authService;
    }

    public record AlocarRequest(Integer idCliente,int idObra, TipoLivro tipoLivro) {}

    @GetMapping("/api/alocacoes")
    public ResponseEntity<?> listarAlocacoes(@RequestHeader(value = "Authorization", required = false) String authorization) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            List<Locacao> locacoes = locacaoService.listarTodas();
            return ResponseEntity.ok(locacoes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/api/alocacao/{id}")
    public ResponseEntity<?> buscarAlocacaoPorId(@RequestHeader(value = "Authorization", required = false) String authorization, @PathVariable int id) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            Locacao locacao = locacaoService.buscarPorId(id);
            return ResponseEntity.ok(locacao);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping("/api/alocar")
    public ResponseEntity<?> alocar(@RequestHeader(value = "Authorization", required = false) String authorization, @RequestBody AlocarRequest request) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            Locacao locacao = locacaoService.alocar(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(locacao);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/api/alocar/renovar")
    public ResponseEntity<?> renovar(@RequestHeader(value = "Authorization", required = false) String authorization, @RequestBody int id) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            Locacao locacao = locacaoService.renovar(id);
            return ResponseEntity.ok(locacao);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/api/alocar/devolver")
    public ResponseEntity<?> devolver(@RequestHeader(value = "Authorization", required = false) String authorization, @RequestBody int id) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            LocacaoService.DevolucaoResponse locacao = locacaoService.devolver(id);
            return ResponseEntity.ok(locacao);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}