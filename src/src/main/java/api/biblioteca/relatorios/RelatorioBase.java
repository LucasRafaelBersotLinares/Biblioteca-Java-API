package api.biblioteca.relatorios;

import java.time.LocalDateTime;
import java.util.List;

public abstract class RelatorioBase<T> {

    public RelatorioResponse<T> executar() {
        List<T> itens = buscarDados(); // Polimorfismo: chama a subclasse concreta
        return new RelatorioResponse<>(
                getTitulo(),
                LocalDateTime.now(),
                itens.size(),
                itens
        );
    }

    public abstract String getChave();

    protected abstract String getTitulo();

    protected abstract List<T> buscarDados();
}