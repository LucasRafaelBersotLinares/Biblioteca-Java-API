package api.biblioteca.relatorios;

import api.biblioteca.models.Locacao;
import api.biblioteca.repositories.LocacaoRepository;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class RelatorioUsuariosAtivos extends RelatorioBase<RelatorioUsuariosAtivos.UsuarioAtividadeDTO> {

    private final LocacaoRepository locacaoRepository;

    public RelatorioUsuariosAtivos(LocacaoRepository locacaoRepository) {
        this.locacaoRepository = locacaoRepository;
    }

    public record UsuarioAtividadeDTO(Integer idUsuario, long totalLocacoes) {}

    @Override
    public String getChave() {
        return "usuarios-ativos";
    }

    @Override
    protected String getTitulo() {
        return "Usuários Mais Ativos";
    }

    @Override
    protected List<UsuarioAtividadeDTO> buscarDados() {
        List<Locacao> locacoes = locacaoRepository.findAll();

        Map<Integer, Long> contagemPorUsuario = locacoes.stream()
                .filter(l -> l.getUsuario() != null)
                .collect(Collectors.groupingBy(
                        l -> l.getUsuario().getIdUsuario(),
                        Collectors.counting()
                ));

        return contagemPorUsuario.entrySet().stream()
                .map(entry -> new UsuarioAtividadeDTO(entry.getKey(), entry.getValue()))
                .sorted(Comparator.comparingLong(UsuarioAtividadeDTO::totalLocacoes).reversed())
                .toList();
    }
}