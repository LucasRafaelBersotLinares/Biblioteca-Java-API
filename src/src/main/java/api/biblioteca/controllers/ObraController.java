package api.biblioteca.controllers;
import api.biblioteca.models.Obra;
import api.biblioteca.services.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import api.biblioteca.models.Usuario;
import api.biblioteca.repositories.UsuarioRepository;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/api")
public class ObraController {

    private final ObraService obraService;
    private final FilaLocacaoService filaLocacaoService;
    private final LocacaoService locacaoService;
    private final LivroService livroService;
    private final AuthService authService;

    public ObraController(ObraService obraService, FilaLocacaoService filaLocacaoService, LocacaoService locacaoService, LivroService livroService, AuthService authService) {
        this.obraService = obraService;
        this.filaLocacaoService = filaLocacaoService;
        this.locacaoService = locacaoService;
        this.livroService = livroService;
        this.authService = authService;
    }

    @GetMapping("/obras")
    public ResponseEntity<?> listarObras(@RequestHeader(value = "Authorization", required = false) String authorization) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            return ResponseEntity.ok(obraService.listarTodas());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PostMapping("/obra/")
    public ResponseEntity<?> criarObra(@RequestHeader(value = "Authorization", required = false) String authorization, @Valid @RequestBody Obra obra) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        if (!authService.validarADM(authorization)){ return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Rota Administrativa."); }
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(obraService.salvar(obra));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/obra/{id}")
    public ResponseEntity<?> buscarObraPorId(@RequestHeader(value = "Authorization", required = false) String authorization, @PathVariable Integer id) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            return ResponseEntity.ok(obraService.buscarPorId(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/obra/")
    public ResponseEntity<?> atualizarObra(@RequestHeader(value = "Authorization", required = false) String authorization, @Valid @RequestBody Obra obra) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        if (!authService.validarADM(authorization)){ return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Rota Administrativa."); }
        try {
            return ResponseEntity.ok(obraService.atualizar(obra));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/obra/inativar/{id}")
    public ResponseEntity<?> inativarObra(@RequestHeader(value = "Authorization", required = false) String authorization, @PathVariable Integer id) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            return ResponseEntity.ok(obraService.inativar(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/obra/fila/{id}")
    public ResponseEntity<?> listarFilaDaObra(@RequestHeader(value = "Authorization", required = false) String authorization, @PathVariable int id) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            return ResponseEntity.ok(obraService.listarFilaDaObra(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/obra/livro/{id}")
    public ResponseEntity<?> listarLivrosDaObra(@RequestHeader(value = "Authorization", required = false) String authorization, @PathVariable Integer id) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            return ResponseEntity.ok(obraService.listarLivrosDaObra(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/obra/locacao/{id}")
    public ResponseEntity<?> listarLocacoesDaObra(@RequestHeader(value = "Authorization", required = false) String authorization, @PathVariable int id) {
        if (!authService.validarToken(authorization)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Token inválido ou usuário inativo.");
        }
        try {
            return ResponseEntity.ok(locacaoService.listarPorObra(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}