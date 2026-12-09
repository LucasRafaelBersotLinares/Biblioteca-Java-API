package api.biblioteca.relatorios;

import api.biblioteca.models.Locacao;
import api.biblioteca.repositories.FilaLocacaoRepository;
import api.biblioteca.repositories.LivroRepository;
import api.biblioteca.repositories.LocacaoRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RelatorioMovimentacao extends RelatorioBase<RelatorioMovimentacao.MovimentacaoResumoDTO> {

    private final LocacaoRepository locacaoRepository;
    private final LivroRepository livroRepository;
    private final FilaLocacaoRepository filaLocacaoRepository;

    public RelatorioMovimentacao(
            LocacaoRepository locacaoRepository,
            LivroRepository livroRepository,
            FilaLocacaoRepository filaLocacaoRepository
    ) {
        this.locacaoRepository = locacaoRepository;
        this.livroRepository = livroRepository;
        this.filaLocacaoRepository = filaLocacaoRepository;
    }

    public record MovimentacaoResumoDTO(
            long totalLocacoes,
            long locacoesEmAberto,
            long locacoesDevolvidas,
            long totalExemplares,
            long itensNaFila
    ) {}

    @Override
    public String getChave() {
        return "movimentacao";
    }

    @Override
    protected String getTitulo() {
        return "Relatório de Movimentação do Acervo";
    }

    @Override
    protected List<MovimentacaoResumoDTO> buscarDados() {
        List<Locacao> locacoes = locacaoRepository.findAll();

        long emAberto = locacoes.stream()
                .filter(l -> l.getDataDevolucao() == null)
                .count();

        long devolvidas = locacoes.size() - emAberto;
        long totalExemplares = livroRepository.count();
        long itensNaFila = filaLocacaoRepository.count();

        return List.of(new MovimentacaoResumoDTO(
                locacoes.size(),
                emAberto,
                devolvidas,
                totalExemplares,
                itensNaFila
        ));
    }
}