package api.biblioteca.controllers;

import api.biblioteca.models.Locacao;
import api.biblioteca.models.Obra;
import api.biblioteca.models.Usuario;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RelatorioController {
    @GetMapping({"/relatório/livro-mais-alugado", "/relatorio/livro-mais-alugado"})
    public ResponseEntity<List<Obra>> livroMaisAlugado() {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @GetMapping({"/relatório/usuarios-ativos", "/relatorio/usuarios-ativos"})
    public ResponseEntity<List<Usuario>> usuariosAtivos() {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @GetMapping({"/relatório/inadimplencia", "/relatorio/inadimplencia"})
    public ResponseEntity<List<Locacao>> inadimplencia() {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }
    @GetMapping("/relatorio/movimentacao")
    public ResponseEntity<List<Locacao>> movimentacao() {
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }
}