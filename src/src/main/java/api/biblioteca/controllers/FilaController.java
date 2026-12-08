package api.biblioteca.controllers;

import api.biblioteca.models.FilaLocacao;
import api.biblioteca.models.TipoLivro;
import api.biblioteca.services.AuthService;
import api.biblioteca.services.FilaLocacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import api.biblioteca.models.Usuario;
import api.biblioteca.repositories.UsuarioRepository;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/api")
public class FilaController {
    public record EntrarFilaRequest(Integer idCliente, TipoLivro tipoObra) {}
    private final FilaLocacaoService filaLocacaoService;
    private final AuthService authService;

    FilaController(FilaLocacaoService filaLocacaoService,UsuarioRepository usuarioRepository, AuthService authService){
        this.filaLocacaoService = filaLocacaoService;
        this.authService = authService;
    }

    @PostMapping("/fila/{idLivro}")
    public ResponseEntity<?> entrarFila(@RequestHeader(value = "Authorization", required = false) String authorization, @PathVariable Integer idLivro, @RequestBody EntrarFilaRequest request) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            FilaLocacao fila = filaLocacaoService.entrarFila(idLivro, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(fila);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}