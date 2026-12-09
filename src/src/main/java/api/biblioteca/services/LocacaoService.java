package api.biblioteca.services;

import api.biblioteca.controllers.AlocacaoController.AlocarRequest;
import api.biblioteca.models.*;
import api.biblioteca.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LocacaoService {

    private final LocacaoRepository locacaoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LivroRepository livroRepository;
    private final ObraRepository obraRepository;
    private  final FilaLocacaoRepository filaLocacaoRepository;

    @Autowired
    private NotificacaoService notificacaoService;

    public LocacaoService(LocacaoRepository locacaoRepository, FilaLocacaoRepository filaLocacaoRepository, ObraRepository obraRepository, UsuarioRepository usuarioRepository, LivroRepository livroRepository) {
        this.locacaoRepository = locacaoRepository;
        this.usuarioRepository = usuarioRepository;
        this.livroRepository = livroRepository;
        this.obraRepository = obraRepository;
        this.filaLocacaoRepository = filaLocacaoRepository;
    }

    public record DevolucaoResponse(
            Locacao locacao,
            Double multa,
            int diasAtraso
    ) {}

    @Transactional(readOnly = true)
    public List<Locacao> listarTodas() {
        return locacaoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Locacao buscarPorId(int id) {
        return locacaoRepository.findById(id).orElseThrow(() -> new RuntimeException("Nao possui Locacao com este ID."));
    }

    public List<Locacao> listarPorObra(int idObra) {
        return locacaoRepository.getByidObra(idObra);
    }

    public Locacao alocar(AlocarRequest request) {

        Usuario usuario = usuarioRepository.findById(request.idCliente().intValue()).orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + request.idCliente()));
        int idObra = request.idObra();

        Obra obra = obraRepository.findById(idObra).orElseThrow(() -> new RuntimeException("Obra não encontrada: " + idObra));
        ;

        Livro livroEscolhido = livroRepository
                .findFirstByObraIdObraAndTipoLivroAndStatus(
                        idObra,
                        request.tipoLivro(),
                        StatusLivro.DISPONIVEL
                )
                .orElseThrow(() -> new RuntimeException("Nenhum exemplar disponível para locação."));

        livroEscolhido.setStatus(StatusLivro.ALUGADO);

        livroRepository.save(livroEscolhido);

        if (request.tipoLivro() == TipoLivro.FISICO)
            obra.setQuantidadeFisica(obra.getQuantidadeFisica() - 1);

        if (request.tipoLivro() == TipoLivro.DIGITAL)
            obra.setQuantidadeFisica(obra.getQuantidadeDigital() - 1);

        Locacao locacao = new Locacao();
        locacao.setUsuario(usuario);
        locacao.setNumeroRenovacao(0);
        locacao.setTipoAlocacao("Fisica");
        locacao.setidObra(request.idObra());
        locacao.setLivro(livroEscolhido);
        locacao.setDataLocacao(LocalDate.now());
        locacao.setDataPrevistaDevolucao(LocalDate.now().plusDays(7));

        notificacaoService.criarNotificacao(usuario.getIdUsuario(), "Você realizou a locação do livro: " + livroEscolhido.getObra().getTitulo());
        return locacaoRepository.save(locacao);
    }

    public Locacao renovar(int id) {
        Locacao locacao = locacaoRepository.findById(id).orElseThrow(() -> new RuntimeException("Locação não encontrada: " + id));

        if (locacao.getDataDevolucao() != null) {
            throw new IllegalStateException("Não é possível renovar uma locação já devolvida.");
        }

        Livro livro = locacao.getLivro();
        if (livro == null) {
            throw new IllegalStateException("Locação sem livro associado.");
        }

        Obra obra = livro.getObra();
        if (obra == null) {
            throw new IllegalStateException("Livro sem obra associada.");
        }

        LocalDate hoje = LocalDate.now();

        if (locacao.getDataPrevistaDevolucao() != null && hoje.isAfter(locacao.getDataPrevistaDevolucao())) {
            throw new IllegalStateException("Não é possível renovar uma locação em atraso.");
        }

        boolean existeFila = filaLocacaoRepository
                .findFirstByObra_IdObraAndTipoLivroOrderByFilaLocacaoIdAsc(obra.getIdObra(), livro.getTipoLivro())
                .isPresent();

        if (existeFila) {
            throw new IllegalStateException("Não é possível renovar: existe fila de espera para esta obra e tipo.");
        }

        LocalDate novaDataPrevista = locacao.getDataPrevistaDevolucao() != null
                ? locacao.getDataPrevistaDevolucao().plusDays(7)
                : hoje.plusDays(7);

        locacao.setDataPrevistaDevolucao(novaDataPrevista);

        Integer renovacoesAtuais = locacao.getNumeroRenovacao();
        locacao.setNumeroRenovacao(renovacoesAtuais +1 );

        notificacaoService.criarNotificacao(locacao.getUsuario().getIdUsuario(), "Você realizou a renovação do livro: " + locacao.getLivro().getObra().getTitulo());
        return locacaoRepository.save(locacao);
    }

    public DevolucaoResponse devolver(int id) {
        Locacao locacao = locacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Locação não encontrada: " + id));

        if (locacao.getDataDevolucao() != null) {
            throw new IllegalStateException("Esta locação já foi devolvida.");
        }

        LocalDate hoje = LocalDate.now();
        locacao.setDataDevolucao(hoje);

        int diasAtraso = 0;
        double multa = 0.0;

        Obra obra = obraRepository.findById(locacao.getidObra()).orElseThrow(() -> new RuntimeException("Obra não encontrada: " + locacao.getidObra()));

        if (locacao.getDataPrevistaDevolucao() != null && hoje.isAfter(locacao.getDataPrevistaDevolucao())) {
            diasAtraso = Math.toIntExact(ChronoUnit.DAYS.between(locacao.getDataPrevistaDevolucao(), hoje));
            multa = obra.getMulta() * diasAtraso;
        }

        Livro livro = locacao.getLivro();

        FilaLocacao proximoDaFila = filaLocacaoRepository
                .findFirstByObra_IdObraAndTipoLivroOrderByFilaLocacaoIdAsc(obra.getIdObra(), livro.getTipoLivro())
                .orElse(null);

        if(proximoDaFila == null)
            livro.setStatus(StatusLivro.DISPONIVEL);
        else
            livro.setStatus(StatusLivro.RESERVADO);

        livroRepository.save(livro);

        if (livro.getTipoLivro() == TipoLivro.FISICO) {
            obra.setQuantidadeFisica(obra.getQuantidadeFisica() + 1);
        } else if (livro.getTipoLivro() == TipoLivro.DIGITAL) {
            obra.setQuantidadeDigital(obra.getQuantidadeDigital() + 1);
        }
        obraRepository.save(obra);

        Locacao locacaoSalva = locacaoRepository.save(locacao);

        notificacaoService.criarNotificacao(locacao.getUsuario().getIdUsuario(), "Você realizou a devolução do livro: " + locacao.getLivro().getObra().getTitulo());
        return new DevolucaoResponse(locacaoSalva, multa, diasAtraso);
    }

    public List<Locacao> listarPorUsuario(int id) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Nao usuario com este ID."));
        return locacaoRepository.getByusuario(usuario);
    }
}