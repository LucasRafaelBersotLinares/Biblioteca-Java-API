package api.biblioteca.controllers;

import api.biblioteca.models.Locacao;
import api.biblioteca.models.Obra;
import api.biblioteca.models.TipoLivro;
import api.biblioteca.services.LocacaoService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AlocacaoController {

    private final LocacaoService locacaoService;

    public AlocacaoController(LocacaoService locacaoService) {
        this.locacaoService = locacaoService;
    }

    public record AlocarRequest(Integer idCliente,int idObra, TipoLivro tipoLivro) {}

    @GetMapping("/api/alocacoes")
    public ResponseEntity<?> listarAlocacoes() {
        try {
            List<Locacao> locacoes = locacaoService.listarTodas();
            return ResponseEntity.ok(locacoes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/api/alocacao/{id}")
    public ResponseEntity<?> buscarAlocacaoPorId(@PathVariable int id) {
        try {
            Locacao locacao = locacaoService.buscarPorId(id);
            return ResponseEntity.ok(locacao);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping("/api/alocar")
    public ResponseEntity<?> alocar(@RequestBody AlocarRequest request) {
        try {
            Locacao locacao = locacaoService.alocar(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(locacao);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/api/alocar/renovar")
    public ResponseEntity<?> renovar(@RequestBody int id) {
        try {
            Locacao locacao = locacaoService.renovar(id);
            return ResponseEntity.ok(locacao);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/api/alocar/devolver")
    public ResponseEntity<?> devolver(@RequestBody int id) {
        try {
            LocacaoService.DevolucaoResponse locacao = locacaoService.devolver(id);
            return ResponseEntity.ok(locacao);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}