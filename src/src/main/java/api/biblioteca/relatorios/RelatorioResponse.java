package api.biblioteca.relatorios;

import java.time.LocalDateTime;
import java.util.List;

public record RelatorioResponse<T>(
        String titulo,
        LocalDateTime geradoEm,
        int totalRegistros,
        List<T> dados
) {}