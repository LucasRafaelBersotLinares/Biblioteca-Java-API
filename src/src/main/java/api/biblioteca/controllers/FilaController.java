package api.biblioteca.controllers;

import api.biblioteca.models.FilaLocacao;
import api.biblioteca.services.FilaLocacaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class FilaController {
    public record EntrarFilaRequest(Integer idCliente, String tipoObra) {}
    private final FilaLocacaoService filaLocacaoService;

    FilaController(FilaLocacaoService filaLocacaoService){
        this.filaLocacaoService = filaLocacaoService;
    }

    @PostMapping("/fila/{idLivro}")
    public ResponseEntity<?> entrarFila(@PathVariable Integer idLivro, @RequestBody EntrarFilaRequest request) {
        try {
            FilaLocacao fila = filaLocacaoService.entrarFila(idLivro, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(fila);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}