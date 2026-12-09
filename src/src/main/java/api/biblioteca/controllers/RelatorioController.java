package api.biblioteca.controllers;

import api.biblioteca.services.AuthService;
import api.biblioteca.services.RelatorioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/relatorio")
public class RelatorioController {

    private final RelatorioService relatorioService;
    private final AuthService authService;

    public RelatorioController(RelatorioService relatorioService, AuthService authService) {
        this.relatorioService = relatorioService;
        this.authService = authService;
    }

    @GetMapping("/{tipo}")
    public ResponseEntity<?> gerarRelatorio(@RequestHeader(value = "Authorization", required = false) String authorization, @PathVariable String tipo) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            return ResponseEntity.ok(relatorioService.gerar(tipo));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}