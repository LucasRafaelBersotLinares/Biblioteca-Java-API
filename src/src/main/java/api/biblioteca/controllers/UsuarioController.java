package api.biblioteca.controllers;

import api.biblioteca.models.FilaLocacao;
import api.biblioteca.models.Locacao;
import api.biblioteca.models.Usuario;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UsuarioController {

    @PostMapping("/cadastrar")
    public ResponseEntity<Usuario> cadastrar(@RequestBody Usuario usuario) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    @GetMapping("/perfil/{id}")
    public ResponseEntity<Usuario> buscarPerfil(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }


    @PutMapping("/perfil/{id}")
    public ResponseEntity<Usuario> atualizarPerfil(@PathVariable Long id, @RequestBody Usuario usuario) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/perfil/locacao/{id}")
    public ResponseEntity<List<Locacao>> listarLocacoesPorUsuario(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/perfil/fila/{id}")
    public ResponseEntity<List<FilaLocacao>> listarFilaPorUsuario(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }

    @PutMapping("/perfil/desativar/{id}")
    public ResponseEntity<Void> desativarPerfil(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }
}