package api.biblioteca.controllers;

import api.biblioteca.services.AuthService;
import api.biblioteca.services.NotificacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notificacoes")
public class NotificacaoController {

    private final AuthService authService;

    @Autowired
    private NotificacaoService notificacaoService;

    public NotificacaoController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/painel/{usuarioId}")
    public ResponseEntity<?> painel(@RequestHeader(value = "Authorization", required = false) String authorization, @PathVariable Integer usuarioId) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            return ResponseEntity.ok(notificacaoService.buscarNotificacoes(usuarioId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
