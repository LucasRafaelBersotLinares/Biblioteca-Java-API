package api.biblioteca.services;

import api.biblioteca.controllers.AlocacaoController.AlocarRequest;
import api.biblioteca.models.*;
import api.biblioteca.repositories.LivroRepository;
import api.biblioteca.repositories.LocacaoRepository;
import api.biblioteca.repositories.ObraRepository;
import api.biblioteca.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class LocacaoService {

    private final LocacaoRepository locacaoRepository;
    private final UsuarioRepository usuarioRepository;
    private final LivroRepository livroRepository;
    private final ObraRepository obraRepository;

    public LocacaoService(LocacaoRepository locacaoRepository, ObraRepository obraRepository, UsuarioRepository usuarioRepository, LivroRepository livroRepository){
        this.locacaoRepository = locacaoRepository;
        this.usuarioRepository = usuarioRepository;
        this.livroRepository = livroRepository;
        this.obraRepository =obraRepository;
    }

    @Transactional(readOnly = true)
    public List<Locacao> listarTodas() {
        return locacaoRepository.findAll();
    }
    @Transactional(readOnly = true)
    public Locacao buscarPorId(int id) {
        return locacaoRepository.findById(id).orElseThrow(()-> new RuntimeException("Nao possui Locacao com este ID."));
    }

    public List<Locacao> listarPorObra(int idObra) {
        return locacaoRepository.getByidObra(idObra);
    }

    public Locacao alocar(AlocarRequest request) {

        Usuario usuario = usuarioRepository.findById(request.idCliente().intValue()).orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + request.idCliente()));
        int idObra = request.idObra();

        Obra obra = obraRepository.findById(idObra).orElseThrow(() -> new RuntimeException("Obra não encontrada: " + idObra));;

        Livro livroEscolhido = livroRepository
                .findFirstByObraIdObraAndTipoLivroAndStatus(
                        idObra,
                        request.tipoLivro(),
                        StatusLivro.DISPONIVEL
                )
                .orElseThrow(() -> new RuntimeException("Nenhum exemplar disponível para locação."));

        livroEscolhido.setStatus(StatusLivro.ALUGADO);

        livroRepository.save(livroEscolhido);

        if(request.tipoLivro() == TipoLivro.FISICO)
            obra.setQuantidadeFisica(obra.getQuantidadeFisica()-1);

        if(request.tipoLivro() == TipoLivro.DIGITAL)
            obra.setQuantidadeFisica(obra.getQuantidadeDigital()-1);

        Locacao locacao = new Locacao();
        locacao.setUsuario(usuario);
        locacao.setLivro(livroEscolhido);
        locacao.setDataLocacao(LocalDate.now());
        locacao.setDataPrevistaDevolucao(LocalDate.now().plusDays(7));


        return locacaoRepository.save(locacao);
    }

    public Locacao renovar(int id) {
        return null;
    }

    public Locacao devolver(int id) {
        return null;
    }

    public List<Locacao> listarPorUsuario(int id) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Nao usuario com este ID."));
        return locacaoRepository.getByusuario(usuario);
    }
}