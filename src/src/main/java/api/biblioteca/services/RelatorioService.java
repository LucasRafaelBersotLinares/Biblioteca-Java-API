package api.biblioteca.services;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RelatorioService {

    public ResponseEntity<Object> gerarMaisAlugados() {
        return ResponseEntity.ok("Relatório: Livros e obras mais alugados");
    }

    public ResponseEntity<Object> gerarUsuariosAtivos() {
        return ResponseEntity.ok("Relatório: Usuários mais ativos do sistema");
    }

    public ResponseEntity<Object> gerarInadimplencia() {
        return ResponseEntity.ok("Relatório: Locações em atraso e pendências financeiras");
    }

    public ResponseEntity<Object> gerarMovimentacaoAcervo() {
        return ResponseEntity.ok(Map.of("retiradas", 120, "devolucoes", 110, "reservas", 15));
    }
}