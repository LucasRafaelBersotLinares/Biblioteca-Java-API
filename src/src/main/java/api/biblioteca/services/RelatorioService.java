package api.biblioteca.services;

import api.biblioteca.relatorios.RelatorioBase;
import api.biblioteca.relatorios.RelatorioResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class RelatorioService {

    private final Map<String, RelatorioBase<?>> relatoriosPorChave;

    public RelatorioService(List<RelatorioBase<?>> relatorios) {
        this.relatoriosPorChave = relatorios.stream()
                .collect(Collectors.toMap(
                        RelatorioBase::getChave,
                        Function.identity()
                ));
    }

    public RelatorioResponse<?> gerar(String tipo) {
        RelatorioBase<?> relatorio = relatoriosPorChave.get(tipo);
        if (relatorio == null) {
            throw new IllegalArgumentException("Tipo de relatório não encontrado: " + tipo);
        }
        return relatorio.executar();
    }
}