package api.biblioteca.controllers;
import api.biblioteca.models.Usuario;
import api.biblioteca.services.FilaLocacaoService;
import api.biblioteca.services.LocacaoService;
import api.biblioteca.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final LocacaoService locacaoService;
    private final FilaLocacaoService filaLocacaoService;

    public UsuarioController(UsuarioService usuarioService, LocacaoService locacaoService, FilaLocacaoService filaLocacaoService) {
        this.usuarioService = usuarioService;
        this.locacaoService = locacaoService;
        this.filaLocacaoService = filaLocacaoService;
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@Valid @RequestBody Usuario usuario) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.cadastrar(usuario));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/perfil/{id}")
    public ResponseEntity<?> buscarPerfil(@PathVariable int id) {
        try {
            return ResponseEntity.ok(usuarioService.buscarPorId(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/perfil/{id}")
    public ResponseEntity<?> atualizarPerfil(@PathVariable int id, @RequestBody Usuario usuario) {
        try {
            return ResponseEntity.ok(usuarioService.atualizarPerfil(id, usuario));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/perfil/locacao/{id}")
    public ResponseEntity<?> listarLocacoesPorUsuario(@PathVariable int id) {
        try {
            return ResponseEntity.ok(usuarioService.listarLocacoesPorUsuario(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/perfil/fila/{id}")
    public ResponseEntity<?> listarFilaPorUsuario(@PathVariable int id) {
        try {
            return ResponseEntity.ok(usuarioService.listarFilaPorUsuario(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/perfil/desativar/{id}")
    public ResponseEntity<?> desativarPerfil(@PathVariable int id) {
        try {
            return ResponseEntity.ok(usuarioService.desativarPerfil(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}