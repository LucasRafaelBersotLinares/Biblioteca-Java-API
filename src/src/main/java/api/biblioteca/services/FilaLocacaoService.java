package api.biblioteca.services;

import api.biblioteca.controllers.FilaController.EntrarFilaRequest;
import api.biblioteca.models.*;
import api.biblioteca.repositories.FilaLocacaoRepository;
import api.biblioteca.repositories.LivroRepository;
import api.biblioteca.repositories.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilaLocacaoService {
    private final FilaLocacaoRepository filaLocacaoRepository;
    private final LivroRepository livroRepository;
    private final UsuarioRepository usuarioRepository;
    private final NotificacaoService notificacaoService;

    public FilaLocacaoService(FilaLocacaoRepository filaLocacaoRepository, LivroRepository livroRepository, UsuarioRepository usuarioRepository, NotificacaoService notificacaoService) {
        this.filaLocacaoRepository = filaLocacaoRepository;
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
        this.notificacaoService = notificacaoService;
    }

    public FilaLocacao entrarFila(int idLivro, EntrarFilaRequest request) {
        Livro livro = livroRepository.findById(idLivro).orElseThrow(() -> new RuntimeException("Livro nao encontrado."));
        Usuario usuario = usuarioRepository.findById(request.idCliente()).orElseThrow(() -> new RuntimeException("Usuario nao encontrado."));

        TipoLivro tipo = request.tipoObra();
        boolean existeDisponivel = livroRepository.existsByObraIdObraAndTipoLivroAndStatus(livro.getObra().getIdObra(), tipo, StatusLivro.DISPONIVEL);
        if (existeDisponivel) {throw new RuntimeException("Existem exemplares disponiveis. Nao e necessario entrar na fila.");}

        FilaLocacao fila = new FilaLocacao();

        fila.setObra(livro.getObra());
        fila.setUsuario(usuario);
        fila.setTipoObra(request.tipoObra());

        notificacaoService.criarNotificacao(usuario.getIdUsuario(), "Você está na fila de emprestimo do livro: " + livro.getObra().getTitulo());
        return filaLocacaoRepository.save(fila);
    }
}