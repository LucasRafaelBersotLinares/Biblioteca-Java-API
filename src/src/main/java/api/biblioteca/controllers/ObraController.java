package api.biblioteca.controllers;
import api.biblioteca.models.Obra;
import api.biblioteca.services.FilaLocacaoService;
import api.biblioteca.services.LivroService;
import api.biblioteca.services.LocacaoService;
import api.biblioteca.services.ObraService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ObraController {

    private final ObraService obraService;
    private final FilaLocacaoService filaLocacaoService;
    private final LocacaoService locacaoService;
    private final LivroService livroService;

    public ObraController(ObraService obraService, FilaLocacaoService filaLocacaoService, LocacaoService locacaoService, LivroService livroService) {
        this.obraService = obraService;
        this.filaLocacaoService = filaLocacaoService;
        this.locacaoService = locacaoService;
        this.livroService = livroService;
    }

    @GetMapping("/obras")
    public ResponseEntity<?> listarObras() {
        try {
            return ResponseEntity.ok(obraService.listarTodas());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/obra/")
    public ResponseEntity<?> criarObra(@Valid @RequestBody Obra obra) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(obraService.salvar(obra));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/obra/{id}")
    public ResponseEntity<?> buscarObraPorId(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(obraService.buscarPorId(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/obra/")
    public ResponseEntity<?> atualizarObra(@Valid @RequestBody Obra obra) {
        try {
            return ResponseEntity.ok(obraService.atualizar(obra));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/obra/inativar/{id}")
    public ResponseEntity<?> inativarObra(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(obraService.inativar(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/obra/fila/{id}")
    public ResponseEntity<?> listarFilaDaObra(@PathVariable int id) {
        try {
            return ResponseEntity.ok(obraService.listarFilaDaObra(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/obra/livro/{id}")
    public ResponseEntity<?> listarLivrosDaObra(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(obraService.listarLivrosDaObra(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/obra/locacao/{id}")
    public ResponseEntity<?> listarLocacoesDaObra(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(locacaoService.listarPorObra(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}