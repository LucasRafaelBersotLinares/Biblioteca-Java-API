package api.biblioteca.relatorios;

import api.biblioteca.models.Locacao;
import api.biblioteca.repositories.LocacaoRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;

@Component
public class RelatorioInadimplencia extends RelatorioBase<RelatorioInadimplencia.InadimplenciaDTO> {

    private final LocacaoRepository locacaoRepository;

    public RelatorioInadimplencia(LocacaoRepository locacaoRepository) {
        this.locacaoRepository = locacaoRepository;
    }

    public record InadimplenciaDTO(
            int idLocacao,
            int idUsuario,
            LocalDate dataPrevistaDevolucao,
            long diasAtraso
    ) {}

    @Override
    public String getChave() {
        return "inadimplencia";
    }

    @Override
    protected String getTitulo() {
        return "Relatório de Inadimplência";
    }

    @Override
    protected List<InadimplenciaDTO> buscarDados() {
        LocalDate hoje = LocalDate.now();

        return locacaoRepository.findAll().stream()
                .filter(l -> l.getDataDevolucao() == null)
                .filter(l -> l.getDataPrevistaDevolucao() != null && l.getDataPrevistaDevolucao().isBefore(hoje))
                .map(l -> new InadimplenciaDTO(
                        l.getIdLocacao(),
                        l.getUsuario() != null ? l.getUsuario().getIdUsuario() : null, // ajuste ao getter real de Usuario
                        l.getDataPrevistaDevolucao(),
                        ChronoUnit.DAYS.between(l.getDataPrevistaDevolucao(), hoje)
                ))
                .sorted(Comparator.comparingLong(InadimplenciaDTO::diasAtraso).reversed())
                .toList();
    }
}