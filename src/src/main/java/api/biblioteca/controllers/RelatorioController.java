package api.biblioteca.controllers;

import api.biblioteca.services.RelatorioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RelatorioController {

    private final RelatorioService relatorioService;

    public RelatorioController(RelatorioService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @GetMapping({"/relatório/livro-mais-alugado", "/relatorio/livro-mais-alugado"})
    public ResponseEntity<?> livroMaisAlugado() {
        try {
            return ResponseEntity.ok(relatorioService.gerarMaisAlugados());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping({"/relatório/usuarios-ativos", "/relatorio/usuarios-ativos"})
    public ResponseEntity<?> usuariosAtivos() {
        try {
            return ResponseEntity.ok(relatorioService.gerarUsuariosAtivos());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping({"/relatório/inadimplencia", "/relatorio/inadimplencia"})
    public ResponseEntity<?> inadimplencia() {
        try {
            return ResponseEntity.ok(relatorioService.gerarInadimplencia());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/relatorio/movimentacao")
    public ResponseEntity<?> movimentacao() {
        try {
            return ResponseEntity.ok(relatorioService.gerarMovimentacaoAcervo());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}